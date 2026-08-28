package net.nebular.survivalmod.item.custom.swords;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.*;
import net.minecraft.world.level.Level;
import net.nebular.survivalmod.components.ModComponents;
import java.util.function.Consumer;

public class SoulSandSword extends Item {
    public SoulSandSword(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if(itemStack.get(ModComponents.Souls) != null) {
            if (!(itemStack.get(ModComponents.Souls) < 30)) {

                WitherSkull witherSkull = new WitherSkull(EntityTypes.WITHER_SKULL, level);
                witherSkull.lerpMotion(player.getHeadLookAngle());
                witherSkull.setPos(player.getEyePosition());
                witherSkull.setOwner(player);

                level.addFreshEntity(witherSkull);

                itemStack.hurtAndBreak(1, player, hand);
                itemStack.set(DataComponents.USE_COOLDOWN, new UseCooldown(5f));

                player.playSound(SoundEvents.WITHER_SHOOT, 2f, 1f);
                itemStack.set(ModComponents.Souls, itemStack.get(ModComponents.Souls) - 30);
                return InteractionResult.CONSUME;
            }
        }
        player.playSound(SoundEvents.ITEM_BREAK.value(), 2f, 1f);
        return InteractionResult.FAIL;
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
            if(itemStack.get(ModComponents.Souls) != null) {
                int souls = itemStack.get(ModComponents.Souls) + 1;
                itemStack.set(ModComponents.Souls, souls);
            }else{
                itemStack.set(ModComponents.Souls, 1);
            }
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> textConsumer, TooltipFlag tooltipFlag) {
        int souls = 0;
        if (itemStack.get(ModComponents.Souls) != null) {
            souls = itemStack.get(ModComponents.Souls);
        }
        int speed = (int) Math.floor((double) souls / 5);
        textConsumer.accept(Component.translatable("itemTooltip.survival_mod.soul_sand_sword", souls).withStyle(ChatFormatting.RED));
    }

    public static String toRoman(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("Number out of range (1–3999): " + number);
        }

        int[] values =    {1000, 900, 500, 400, 100, 90,  50,  40,  10,  9,   5,   4,   1};
        String[] symbols ={"M",  "CM","D", "CD","C", "XC","L", "XL","X", "IX","V", "IV","I"};

        StringBuilder result = new StringBuilder();
        int i = 0;
        while (number > 0) {
            while (number >= values[i]) {
                number -= values[i];
                result.append(symbols[i]);
            }
            i++;
        }
        return result.toString();
    }
}
