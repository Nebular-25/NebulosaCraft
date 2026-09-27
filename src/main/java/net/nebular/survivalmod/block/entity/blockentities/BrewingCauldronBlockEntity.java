package net.nebular.survivalmod.block.entity.blockentities;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.nebular.survivalmod.datagen.advancements.ModCriterions;
import net.nebular.survivalmod.block.entity.ImplementedInventory;
import net.nebular.survivalmod.block.entity.ModBlockEntity;
import net.nebular.survivalmod.datagen.recipe.ModRecipes;
import net.nebular.survivalmod.datagen.recipe.custom.BrewingCauldronRecipe;
import net.nebular.survivalmod.datagen.recipe.custom.BrewingCauldronRecipeInput;
import net.nebular.survivalmod.effects.potions.ModPotions;
import net.nebular.survivalmod.menu.custom.BrewingCauldronMenu;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class BrewingCauldronBlockEntity extends BlockEntity implements ExtendedMenuProvider<BlockPos>, ImplementedInventory {
    public final NonNullList<ItemStack> inventory = NonNullList.withSize(4, ItemStack.EMPTY);

    private ItemStack water_bottle = new ItemStack(Items.POTION);

    private static final int OUTPUT_SLOT = 0;
    private static final int WATER_SLOT = 1;
    private static final int POTION_SLOT = 2;
    private static final int INGREDIENT_SLOT = 3;

    private final ContainerData data;
    private int progress = 0;
    private int maxProgress = 600;
    private int heat = 0;
    private int maxHeat = 9;
    private int water = 0;
    private int maxWater = 9;

    public BrewingCauldronBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntity.BREWING_CAULDRON_ENTITY, worldPosition, blockState);
        water_bottle.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WATER));
        this.data = new ContainerData() {
            @Override
            public int get(int dataId) {
                return switch (dataId) {
                    case 0 -> BrewingCauldronBlockEntity.this.progress;
                    case 1 -> BrewingCauldronBlockEntity.this.maxProgress;
                    case 2 -> BrewingCauldronBlockEntity.this.heat;
                    case 3 -> BrewingCauldronBlockEntity.this.maxHeat;
                    case 4 -> BrewingCauldronBlockEntity.this.water;
                    case 5 -> BrewingCauldronBlockEntity.this.maxWater;
                    default -> 0;
                };
            }

            @Override
            public void set(int dataId, int value) {
                switch (dataId) {
                    case 0: BrewingCauldronBlockEntity.this.progress = value;
                    case 1: BrewingCauldronBlockEntity.this.maxProgress = value;
                    case 2: BrewingCauldronBlockEntity.this.heat = value;
                    case 3: BrewingCauldronBlockEntity.this.maxHeat = value;
                    case 4: BrewingCauldronBlockEntity.this.water = value;
                    case 5: BrewingCauldronBlockEntity.this.maxWater = value;
                }
            }

            @Override
            public int getCount() {
                return 6;
            }
        };
    }

    public void setHeat(int heat) {
        this.heat = heat;
        setChanged();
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
        return Component.translatable("block.survival-mod.brewing_cauldron");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new BrewingCauldronMenu(containerId, inventory, this , this.data);
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if(hasRecipe() && isOutputSlotEmpty()){
            increaseCraftingProgress();
            setChanged(level,pos, state);

            if(hasCraftingFinished()) {
                craftItem();
                resetProgress();
                for(int i = 0; i < level.players().size(); i++) {
                    ModCriterions.BREWING_CAULDRON_DONE_BREWING.trigger((ServerPlayer) level.players().get(i));
                }
            }
        }else{
            resetProgress();
        }
        if(canFillWaterSlot()){
            fillUpWaterSlot();
        }
    }

    private boolean canFillWaterSlot() {
        Map<Item, Integer> waterMap = Map.ofEntries(
                Map.entry(water_bottle.getItem(), 1),
                Map.entry(Items.WATER_BUCKET, 4)
        );
        if(inventory.get(WATER_SLOT) != ItemStack.EMPTY) {
            if (waterMap.get(inventory.get(WATER_SLOT).getItem()) != null) {
                int slotWater = waterMap.get(inventory.get(WATER_SLOT).getItem());
                int totalWater = slotWater + this.water;

                return waterMap.containsKey(inventory.get(WATER_SLOT).getItem()) && totalWater <= this.maxWater;
            }
        }
        return false;
    }

    private void fillUpWaterSlot() {
        Map<Item, Integer> waterMap = Map.ofEntries(
                Map.entry(water_bottle.getItem(), 1),
                Map.entry(Items.WATER_BUCKET, 4)
        );
        Map<Item, Item> remainderMap = Map.ofEntries(
                Map.entry(water_bottle.getItem(), Items.GLASS_BOTTLE),
                Map.entry(Items.WATER_BUCKET, Items.BUCKET)
        );
        int slotWater = waterMap.get(inventory.get(WATER_SLOT).getItem());
        int totalWater = slotWater + this.water;
        Item remainder = remainderMap.get(inventory.get(WATER_SLOT).getItem());
        water=totalWater;
        inventory.set(WATER_SLOT, new ItemStack(remainder));
    }


    private boolean hasRecipe() {
        Optional<RecipeHolder<BrewingCauldronRecipe>> recipe = getCurrentRecipe();
        if (recipe.isEmpty()){
            return false;
        }

        Ingredient ingredient = recipe.get().value().ingredient();
        List<MobEffectInstance> potion = recipe.get().value().inputItem().create().get(DataComponents.POTION_CONTENTS).customEffects();
        int heat = recipe.get().value().heat();
        int water = recipe.get().value().water();

        boolean hasCorrectInput = Ingredient.of(inventory.get(INGREDIENT_SLOT).getItem()).equals(ingredient);
        boolean hasCorrectPotion = inventory.get(POTION_SLOT).get(DataComponents.POTION_CONTENTS).customEffects().equals(potion);
        boolean hasHeat = this.heat >= heat;
        boolean hasWater = this.water >= water;

        return hasCorrectInput && hasCorrectPotion && hasHeat && hasWater;
    }

    public Optional<RecipeHolder<BrewingCauldronRecipe>> getCurrentRecipe() {
        return ((ServerLevel) level).recipeAccess()
                .getRecipeFor(ModRecipes.BREWING_CAULDRON_TYPE,
                new BrewingCauldronRecipeInput(inventory.get(POTION_SLOT), inventory.get(INGREDIENT_SLOT) ,heat, water), level);
    }

    private void craftItem() {
        Optional<RecipeHolder<BrewingCauldronRecipe>> recipe = getCurrentRecipe();
        ItemStack output = recipe.get().value().output().create();
        this.water = this.water - recipe.get().value().water();

        inventory.set(INGREDIENT_SLOT, inventory.get(INGREDIENT_SLOT).copyWithCount(inventory.get(INGREDIENT_SLOT).getCount() - 1));
        inventory.set(POTION_SLOT, ItemStack.EMPTY);
        inventory.set(OUTPUT_SLOT, output.copyWithCount(inventory.get(OUTPUT_SLOT).getCount() + output.getCount()));
    }

    private boolean isOutputSlotEmpty() {
        return this.inventory.get(OUTPUT_SLOT).isEmpty();
    }

    private void increaseCraftingProgress() {
        progress++;
    }

    private boolean hasCraftingFinished() {
        return progress >= maxProgress;
    }

    private void resetProgress() {
        progress = 0;
        maxProgress = 120;
    }


    @Override
    protected void saveAdditional(ValueOutput output) {
        output.putInt("progress", this.progress);
        output.putInt("max_progress", this.maxProgress);
        output.putInt("heat", this.heat);
        output.putInt("max_heat", this.maxHeat);
        output.putInt("water", this.water);
        output.putInt("max_water", this.maxWater);

        ContainerHelper.saveAllItems(output, this.inventory);
        super.saveAdditional(output);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);

        this.progress = input.getIntOr("progress", 0);
        this.maxProgress = input.getIntOr("max_progress", 120);
        this.heat = input.getIntOr("heat", 0);
        this.maxHeat = input.getIntOr("max_heat", 9);
        this.water = input.getIntOr("water", 0);
        this.maxWater = input.getIntOr("max_water", 9);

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
