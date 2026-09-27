package net.nebular.survivalmod.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;

import java.util.List;

public record ConnectingComponent(BlockPos pos, boolean connected) {
    public static final Codec<ConnectingComponent> CODEC = RecordCodecBuilder.create(builder -> {
        return builder.group(
                BlockPos.CODEC.fieldOf("pos").forGetter((ConnectingComponent::pos)),
                Codec.BOOL.fieldOf("connected").forGetter(ConnectingComponent::connected)
        ).apply(builder, ConnectingComponent::new);
    });
}
