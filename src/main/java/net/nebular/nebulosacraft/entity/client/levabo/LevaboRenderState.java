package net.nebular.nebulosacraft.entity.client.levabo;

import net.minecraft.client.renderer.entity.state.ChickenRenderState;
import net.minecraft.world.entity.AnimationState;
import net.nebular.nebulosacraft.entity.variant.LevaboVariant;

public class LevaboRenderState extends ChickenRenderState {
        public final AnimationState idlingAnimation = new AnimationState();
        public final AnimationState fallingAnimation = new AnimationState();
        public final AnimationState sittingAnimation = new AnimationState();
        public LevaboVariant variant;

}
