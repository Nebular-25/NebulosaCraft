package net.nebular.nebulosacraft.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.nebular.nebulosacraft.entity.custom.levabo.LevaboEntity;
import net.nebular.nebulosacraft.entity.variant.LevaboVariant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PowderSnowBlock.class)
public class PowderSnowBlockMixin {
	@Inject(at = @At("HEAD"), method = "canEntityWalkOnPowderSnow", cancellable = true)
	private static void init(Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if(entity instanceof LevaboEntity levaboEntity){
           if(levaboEntity.getVariant().equals(LevaboVariant.SNOW)){
               cir.setReturnValue(true);
               cir.cancel();
           }
        }
	}
}