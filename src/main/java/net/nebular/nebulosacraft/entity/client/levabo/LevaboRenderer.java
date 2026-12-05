package net.nebular.nebulosacraft.entity.client.levabo;

import com.google.common.collect.Maps;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.nebular.nebulosacraft.NebulosaCraft;
import net.nebular.nebulosacraft.entity.client.ModModelLayerLocation;
import net.nebular.nebulosacraft.entity.custom.levabo.LevaboEntity;
import net.nebular.nebulosacraft.entity.variant.LevaboVariant;

import java.util.Map;

public class LevaboRenderer extends MobRenderer<LevaboEntity, LevaboRenderState, LevaboModel> {
    private static final Map<LevaboVariant, Identifier> VARIANT_TO_TEXTURE =
            Util.make(Maps.newEnumMap(LevaboVariant.class), map -> {
                map.put(LevaboVariant.SAND, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "textures/entity/levabo/levabo_sand.png"));
                map.put(LevaboVariant.SNOW, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "textures/entity/levabo/levabo_snow.png"));
                map.put(LevaboVariant.FOREST, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "textures/entity/levabo/levabo_forest.png"));
                map.put(LevaboVariant.STONE, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "textures/entity/levabo/levabo_stone.png"));
                map.put(LevaboVariant.CHERRY_BLOSSOM, Identifier.fromNamespaceAndPath(NebulosaCraft.MOD_ID, "textures/entity/levabo/levabo_cherry_blossom.png"));
            });

    public LevaboRenderer(EntityRendererProvider.Context context) {
            super(context, new LevaboModel(context.bakeLayer(ModModelLayerLocation.LEVABO)), 0.45f);
    }

    @Override
    public Identifier getTextureLocation(LevaboRenderState state) {return VARIANT_TO_TEXTURE.get(state.variant);}

    @Override
    public LevaboRenderState createRenderState() {
        return new LevaboRenderState();
    }

    @Override
    public void extractRenderState(LevaboEntity entity, LevaboRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);

        state.fallingAnimation.copyFrom(entity.fallingAnimationState);
        state.sittingAnimation.copyFrom(entity.sittingAnimationState);
        state.variant = entity.getVariant();
    }
}
