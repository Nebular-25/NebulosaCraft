package net.nebular.survivalmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class LevaboModel extends EntityModel<LevaboRenderState> {
    private final ModelPart right_wing;
    private final ModelPart left_wing;
    private final ModelPart left_leg;
    private final ModelPart right_leg;
    private final ModelPart head;
    private final ModelPart body;

    private final KeyframeAnimation walkingAnimation;
    private final KeyframeAnimation idlingAnimation;
    private final KeyframeAnimation fallingAnimation;

    public LevaboModel(ModelPart root) {
        super(root);
        this.right_wing = root.getChild("right_wing");
        this.left_wing = root.getChild("left_wing");
        this.left_leg = root.getChild("left_leg");
        this.right_leg = root.getChild("right_leg");
        this.head = root.getChild("head");
        this.body = root.getChild("body");

        this.walkingAnimation = LevaboAnimation.WALK.bake(root);
        this.idlingAnimation = AnimationDefinition.Builder.withLength(1F).looping().build().bake(root);
        this.fallingAnimation = LevaboAnimation.FALLING.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition right_wing = partdefinition.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(30, 24).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(-4.0F, 7.0F, -5.0F));

        PartDefinition left_wing = partdefinition.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 24).addBox(0.0F, 0.0F, 0.0F, 1.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 7.0F, -5.0F));

        PartDefinition left_leg = partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(48, 0).addBox(-2.0F, 10.0F, -4.0F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(56, 51).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 14.0F, 0.0F));

        PartDefinition right_leg = partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(56, 51).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 5).addBox(-2.0F, 10.0F, -4.0F, 4.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 14.0F, 0.0F));

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 46).addBox(-6.995F, -19.965F, -3.98F, 6.0F, 6.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(48, 10).addBox(-3.995F, -23.965F, -1.98F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(28, 46).addBox(-5.995F, -15.985F, -1.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(56, 46).addBox(-6.0F, -17.0F, -7.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 14.0F, -8.0F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.7432F, 11.965F, 4.9426F, 8.0F, 8.0F, 16.0F, new CubeDeformation(0.0F))
                .texOffs(44, 46).addBox(1.2568F, 7.965F, 20.9426F, 0.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.2568F, -5.965F, -12.9426F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(LevaboRenderState state) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyHeadRotation(state.yRot, state.xRot);

        this.walkingAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2f, 2.5f);
        this.fallingAnimation.apply(state.fallingAnimation, state.ageInTicks, 2f);
        this.idlingAnimation.apply(state.idlingAnimation, state.ageInTicks, 1f);
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45);

        this.head.yRot = headYaw * ((float)Math.PI / 180f);
        this.head.xRot = headPitch *  ((float)Math.PI / 180f);
    }
}
