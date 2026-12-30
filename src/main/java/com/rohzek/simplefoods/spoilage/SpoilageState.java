package com.rohzek.simplefoods.spoilage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

/**
 * When (in level game time) this stack started aging. Everything else about
 * spoilage is derived from this single value, so nothing ever has to tick.
 */
public record SpoilageState(long startTime) {
    public static final SpoilageState UNSTAMPED = new SpoilageState(-1L);

    public static final Codec<SpoilageState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.LONG.fieldOf("start_time").forGetter(SpoilageState::startTime)
    ).apply(instance, SpoilageState::new));

    public static final StreamCodec<ByteBuf, SpoilageState> STREAM_CODEC =
            ByteBufCodecs.VAR_LONG.map(SpoilageState::new, SpoilageState::startTime);
}
