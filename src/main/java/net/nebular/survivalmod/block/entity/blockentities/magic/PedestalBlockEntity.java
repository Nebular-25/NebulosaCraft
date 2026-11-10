package net.nebular.survivalmod.block.entity.blockentities.magic;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.nebular.survivalmod.block.custom.magic_blocks.Pedestal;
import net.nebular.survivalmod.block.entity.ImplementedInventory;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import net.nebular.survivalmod.datagen.advancements.ModCriterions;
import net.nebular.survivalmod.datagen.recipe.ModRecipes;
import net.nebular.survivalmod.datagen.recipe.custom.PedestalRecipe;
import net.nebular.survivalmod.datagen.recipe.custom.PedestalRecipeInput;
import net.nebular.survivalmod.menu.custom.PedestalMenu;
import net.nebular.survivalmod.tags.ModTags;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class PedestalBlockEntity extends BlockEntity implements ExtendedMenuProvider<BlockPos>, ImplementedInventory {
    public final NonNullList<ItemStack> inventory = NonNullList.withSize(10, ItemStack.EMPTY);

    private static final int OUTPUT_SLOT = 0;
    private static final int INPUT_SLOT_TOP = 1;
    private static final int INPUT_SLOT_TOP_LEFT = 2;
    private static final int INPUT_SLOT_LEFT = 3;
    private static final int INPUT_SLOT_BOTTOM_LEFT = 4;
    private static final int INPUT_SLOT_BOTTOM = 5;
    private static final int INPUT_SLOT_BOTTOM_RIGHT = 6;
    private static final int INPUT_SLOT_RIGHT = 7;
    private static final int INPUT_SLOT_TOP_RIGHT = 8;
    private static final int DUST_INPUT = 9;

    public final ContainerData data;
    private int progress = 0;
    private int maxProgress = 600;
    private int ticksSinceLast = 0;
    private int dust = 0;

    public PedestalBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntity.PEDESTAL, worldPosition, blockState);
        this.data = new ContainerData() {
            @Override
            public int get(int dataId) {
                return switch (dataId) {
                    case 0 -> PedestalBlockEntity.this.progress;
                    case 1 -> PedestalBlockEntity.this.maxProgress;
                    case 2 -> PedestalBlockEntity.this.dust;
                    default -> 0;
                };
            }

            @Override
            public void set(int dataId, int value) {
                switch (dataId) {
                    case 0: PedestalBlockEntity.this.progress = value;
                    case 1: PedestalBlockEntity.this.maxProgress = value;
                }
            }

            @Override
            public int getCount() {
                return 4;
            }
        };
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return inventory;
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer serverPlayer) {
        return this.worldPosition;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.survival-mod.pedestal");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new PedestalMenu(containerId, inventory, this , this.data);
    }


    public void tick(Level level, BlockPos pos, BlockState state, PedestalBlockEntity entity) {
        if(state.getValue(Pedestal.POWERED) != (entity.progress > 0)) {
            state = state.setValue(Pedestal.POWERED, (entity.progress > 0));
            level.setBlock(pos, state, 3);
            setChanged(level, pos, state);
        }

        if(inventory.get(DUST_INPUT).is(ModTags.Items.MAGIC_DUST)){
            if(entity.dust + 1 <= 100) {
                entity.dust = entity.dust + 1;
                inventory.set(DUST_INPUT, inventory.get(DUST_INPUT).copyWithCount(inventory.get(DUST_INPUT).count() - 1));
            }
        }

        if(hasRecipe()){
            ticksSinceLast++;
            if(ticksSinceLast > 20){
                dust--;
                ticksSinceLast = 0;
            }

            entity.maxProgress = 300;

            increaseCraftingProgress();

            if(hasCraftingFinished()) {
                craftItem();
                resetProgress();
            }
        }else{
            if(this.data.get(0) > 0){
                progress--;
            }
        }

        setChanged(level, pos, state);
    }


    private boolean hasRecipe() {
        Optional<RecipeHolder<PedestalRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()){
            return false;
        }

        PedestalRecipeInput pedestalRecipeInput = new PedestalRecipeInput(
                inventory.get(INPUT_SLOT_TOP), inventory.get(INPUT_SLOT_TOP_LEFT), inventory.get(INPUT_SLOT_LEFT),
                inventory.get(INPUT_SLOT_BOTTOM_LEFT), inventory.get(INPUT_SLOT_BOTTOM), inventory.get(INPUT_SLOT_BOTTOM_RIGHT),
                inventory.get(INPUT_SLOT_RIGHT), inventory.get(INPUT_SLOT_TOP_RIGHT));

        ItemStack output = recipe.get().value().assemble(pedestalRecipeInput);

        boolean hasCorrectInput = true;
        for(int i = 0; i < 8; i++){
            Item inventoryItem = inventory.get(i + 1).getItem();
            if(inventoryItem.equals(Items.AIR)){
                hasCorrectInput = false;
            }else {
                if (!Objects.equals(recipe.get().value().getIngredient(i), Ingredient.of(inventoryItem))) {
                    hasCorrectInput = false;
                }
            }
        }
        boolean isAmountRight = canUseOutputSlot(output.getCount());
        boolean enoughDust = dust > 0;

        return hasCorrectInput && isAmountRight && enoughDust;
    }

    public Optional<RecipeHolder<PedestalRecipe>> getCurrentRecipe() {
        for (int i = 1; i < 9; i++) {
            if (inventory.get(i).equals(ItemStack.EMPTY)) {
                return Optional.empty();
            }
        }
        PedestalRecipeInput pedestalRecipeInput = new PedestalRecipeInput(
                inventory.get(INPUT_SLOT_TOP), inventory.get(INPUT_SLOT_TOP_LEFT), inventory.get(INPUT_SLOT_LEFT),
                inventory.get(INPUT_SLOT_BOTTOM_LEFT), inventory.get(INPUT_SLOT_BOTTOM), inventory.get(INPUT_SLOT_BOTTOM_RIGHT),
                inventory.get(INPUT_SLOT_RIGHT), inventory.get(INPUT_SLOT_TOP_RIGHT));

        List<RecipeHolder<PedestalRecipe>> recipeList = ((ServerLevel) level).recipeAccess().getAllOfType(ModRecipes.PEDESTAL_TYPE).stream().toList();
        RecipeHolder<PedestalRecipe> recipe;
        for (int i = 0; i < recipeList.size(); i++) {
            RecipeHolder<PedestalRecipe> RecipeHolder = recipeList.get(i);
            if (RecipeHolder.value().matchesRecipe(RecipeHolder, pedestalRecipeInput, level)) {
                recipe = RecipeHolder;
                return Optional.of(recipe);
            }
        }
        return Optional.empty();
    }

    private void craftItem() {
        Optional<RecipeHolder<PedestalRecipe>> recipe = getCurrentRecipe();
        PedestalRecipeInput input = new PedestalRecipeInput(
                inventory.get(INPUT_SLOT_TOP), inventory.get(INPUT_SLOT_TOP_LEFT), inventory.get(INPUT_SLOT_LEFT),
                inventory.get(INPUT_SLOT_BOTTOM_LEFT), inventory.get(INPUT_SLOT_BOTTOM), inventory.get(INPUT_SLOT_BOTTOM_RIGHT),
                inventory.get(INPUT_SLOT_RIGHT), inventory.get(INPUT_SLOT_TOP_RIGHT));
        ItemStack output = recipe.get().value().assemble(input);

        for(int i = 1; i < 9; i++) {
            inventory.set(i, inventory.get(i).copyWithCount(inventory.get(i).getCount() - 1));
        }
        inventory.set(OUTPUT_SLOT, output.copyWithCount(inventory.get(OUTPUT_SLOT).getCount() + output.getCount()));
    }

    private boolean canUseOutputSlot(int count) {
        int maxCount = inventory.get(OUTPUT_SLOT).isEmpty() ? 64 : inventory.get(OUTPUT_SLOT).getMaxStackSize();
        int currentCount = inventory.get(OUTPUT_SLOT).getCount();

        return maxCount >= currentCount + count;
    }

    private void increaseCraftingProgress() {
        progress++;
    }

    private boolean hasCraftingFinished() {
        return progress >= maxProgress;
    }

    private void resetProgress() {
        progress = 0;
        maxProgress = 600;
    }


    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("progress", this.progress);
        output.putInt("max_progress", this.maxProgress);

        output.putInt("dust", this.dust);

        output.putInt("ticks_since_last", this.ticksSinceLast);

        ContainerHelper.saveAllItems(output, this.inventory);
        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.progress = input.getIntOr("progress", 0);
        this.maxProgress = input.getIntOr("max_progress", 120);

        this.dust = input.getIntOr("dust", 0);

        this.ticksSinceLast = input.getIntOr("ticks_since_last", 0);

        ContainerHelper.loadAllItems(input, this.inventory);
    }

    public void drops() {
        Containers.dropContents(this.level, this.worldPosition, inventory);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) {
        return saveWithoutMetadata(registryLookup);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void setChanged() {
        super.setChanged();

        if (level == null) return;

        BlockState state = getBlockState();
        level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_ALL);
    }
}
