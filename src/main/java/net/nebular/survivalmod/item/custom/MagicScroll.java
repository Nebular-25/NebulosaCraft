package net.nebular.survivalmod.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.nebular.survivalmod.components.ModComponents;
import net.nebular.survivalmod.item.custom.spells.EndSpell;
import net.nebular.survivalmod.item.custom.spells.FireSpell;
import net.nebular.survivalmod.item.custom.spells.IceSpell;

import java.util.function.Consumer;

public class MagicScroll extends Item {

    public MagicScroll(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        ItemStack itemStack = user.getItemInHand(hand);
        if(itemStack.get(ModComponents.MAGIC_SCROLL_SPELL) != null) {
            user.startUsingItem(hand);
            return InteractionResult.CONSUME;
        }
        return InteractionResult.FAIL;
    }

    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
        return 1;
    }

    public ItemUseAnimation getUseAnimation(ItemStack itemStack) {return ItemUseAnimation.TRIDENT;}

    @Override
    public ItemStack finishUsingItem(ItemStack itemStack, Level level, LivingEntity entity) {
            if (entity instanceof Player player) {
                InteractionHand hand = player.getUsedItemHand();
                if (itemStack.get(ModComponents.MAGIC_SCROLL_SPELL) != null) {
                    if (!level.isClientSide()) {
                        ItemStack item = player.getItemInHand(hand);
                        String spell = item.get(ModComponents.MAGIC_SCROLL_SPELL);
                        item.hurtAndBreak(1, player, hand);
                        assert spell != null;
                        useSpell(spell, level, player);
                    } else {
                        player.playSound(SoundEvents.ILLUSIONER_CAST_SPELL);
                    }
                }
            }
        return itemStack;
    }

    public void useSpell(String spell, Level level, Player player) {
        if(spell.equals("Dragon Breath")){
            EndSpell.dragon_fireball(level, player);
        }
        if(spell.equals("Summon Ender Chest")){
            EndSpell.summon_ender_chest(level, player);
        }
        if(spell.equals("Swap")){
            EndSpell.swap(level, player);
        }
        if(spell.equals("Recall")){
            EndSpell.recall(level, player);
        }

        if(spell.equals("Fireball")) {
            FireSpell.fireball(level, player);
        }
        if(spell.equals("Blaze Storm")) {
            FireSpell.blazeStorm(level, player);
        }

        if(spell.equals("Ice Wall")){
            IceSpell.ice_wall(level, player);
        }
    }

    @Override
    public void appendHoverText(ItemStack itemStack, Item.TooltipContext context, TooltipDisplay display,
                                Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if(itemStack.get(ModComponents.MAGIC_SCROLL_SPELL) != null
                && itemStack.get(ModComponents.MAGIC_SCROLL_MANA_COST) != null) {

            String spell = itemStack.get(ModComponents.MAGIC_SCROLL_SPELL);
            int mana_cost = itemStack.get(ModComponents.MAGIC_SCROLL_MANA_COST);

            if (Minecraft.getInstance().hasShiftDown()) {
               builder.accept(Component.translatable("itemTooltip.survival_mod.magic_scroll.spell", spell).withStyle(ChatFormatting.AQUA));
                builder.accept(Component.translatable("itemTooltip.survival_mod.magic_scroll.mana_cost", mana_cost).withStyle(ChatFormatting.AQUA));
            } else {
                builder.accept(Component.translatable("itemTooltip.survival_mod.magic_scroll.spell", spell).withStyle(ChatFormatting.AQUA));
                builder.accept(Component.translatable("itemTooltip.survival_mod.magic_scroll.shift_for_more").withStyle(ChatFormatting.DARK_GRAY));
            }
        }
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}
