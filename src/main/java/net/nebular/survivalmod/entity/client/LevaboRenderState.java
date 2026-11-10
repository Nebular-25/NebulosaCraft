package net.nebular.survivalmod.entity.client;

import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;
import net.nebular.survivalmod.entity.variant.LevaboVariant;

public class LevaboRenderState extends ChickenRenderState {
        public final AnimationState idlingAnimation = new AnimationState();
        public final AnimationState fallingAnimation = new AnimationState();
        public LevaboVariant variant;

}
