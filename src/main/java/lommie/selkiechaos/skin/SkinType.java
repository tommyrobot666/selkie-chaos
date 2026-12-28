package lommie.selkiechaos.skin;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import lommie.selkiechaos.SelkieChaos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Optional;

public abstract class SkinType {
    public static Codec<SkinType> CODEC = RecordCodecBuilder.create(skinTypeInstance ->
            skinTypeInstance.group(
                    Identifier.CODEC.fieldOf("id").forGetter(SkinType::getId)
            ).apply(skinTypeInstance,SkinType::fromId));
    public static StreamCodec<ByteBuf,SkinType> STREAM_CODEC = Identifier.STREAM_CODEC.map(SkinType::fromId,SkinType::getId);

    static SkinType fromId(Identifier id) {
        return SelkieChaos.SKIN_TYPES.get(id).orElseThrow().value();
    }

    abstract Identifier getId();
    abstract List<Power> getPowers(Optional<CompoundTag> additionalData);
}
