package lommie.selkiechaos.skin;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public record SkinData(Optional<UUID> player, SkinType skinType, Optional<CompoundTag> additionalData) {
    public static Codec<SkinData> CODEC = RecordCodecBuilder.create(skinDataInstance ->
            skinDataInstance.group(
                    UUIDUtil.CODEC.optionalFieldOf("player").forGetter(SkinData::player),
                    SkinType.CODEC.fieldOf("skinType").forGetter(SkinData::skinType),
                    CompoundTag.CODEC.optionalFieldOf("additionalData").forGetter(SkinData::additionalData)
            ).apply(skinDataInstance,SkinData::new));
    public static StreamCodec<ByteBuf,SkinData> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.optional(UUIDUtil.STREAM_CODEC),SkinData::player,
            SkinType.STREAM_CODEC,SkinData::skinType,
            ByteBufCodecs.OPTIONAL_COMPOUND_TAG,SkinData::additionalData,
            SkinData::new
    );

    public List<Power> getPowers(){
        return skinType.getPowers(additionalData);
    }

    public SkinData withOwner(UUID player) {
        return new SkinData(Optional.of(player),skinType,additionalData);
    }

    public String getSkinLooksVariant(){
        return skinType.getSkinLooksVariant(additionalData).toLowerCase();
    }
}
