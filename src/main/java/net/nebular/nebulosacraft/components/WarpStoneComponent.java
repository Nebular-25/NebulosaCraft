package net.nebular.nebulosacraft.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;

import java.util.List;

public record WarpStoneComponent(List<BlockPos> warpPos, List<String> warpName, int selectedWarp, boolean canWarp) {
    public static final Codec<WarpStoneComponent> CODEC = RecordCodecBuilder.create(builder -> {
        return builder.group(
                BlockPos.CODEC.listOf().fieldOf("warpPos").forGetter((WarpStoneComponent::warpPos)),
                Codec.STRING.listOf().fieldOf("warpName").forGetter(WarpStoneComponent::warpName),
                Codec.INT.fieldOf("selectedWarp").forGetter(WarpStoneComponent::selectedWarp),
                Codec.BOOL.fieldOf("canWarp").forGetter(WarpStoneComponent::canWarp)
        ).apply(builder, WarpStoneComponent::new);
    });
}
