package lommie.selkiechaos.skin;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import lommie.selkiechaos.SelkieChaos;
import lommie.selkiechaos.items.ModComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;

public abstract class SkinType {
    public static Codec<SkinType> CODEC = RecordCodecBuilder.create(skinTypeInstance ->
            skinTypeInstance.group(
                    Identifier.CODEC.fieldOf("id").forGetter(SkinType::getId)
            ).apply(skinTypeInstance,SkinType::fromId));
    public static StreamCodec<ByteBuf,SkinType> STREAM_CODEC = Identifier.STREAM_CODEC.map(SkinType::fromId,SkinType::getId);

    private final int rawId;
    private final Identifier id;

    public SkinType(Identifier id) {
        this.id = id;
        this.rawId = SelkieChaos.SKIN_TYPES.size();
    }


    public static SkinType fromId(Identifier id) {
        return SelkieChaos.SKIN_TYPES.get(id).orElseThrow().value();
    }
    public Identifier getId() {
        return this.id;
    }
    public int getRawId() {
        return this.rawId;
    }
    public ItemStack lootItem(){
        ItemStack stack = assocatedItem().getDefaultInstance();
        stack.set(ModComponents.SKIN_DATA, new SkinData(Optional.empty(),this,randomAdditionalData()));
        return stack;
    }

    public abstract List<Power> getPowers(Optional<CompoundTag> additionalData);
    /// Generic instance
    public abstract Optional<CompoundTag> defaultAdditionalData();
    public abstract Item assocatedItem();
    public String getSkinLooksVariant(Optional<CompoundTag> additionalData) {
        return "";
    }
    /// Found as loot
    public abstract Optional<CompoundTag> randomAdditionalData();
}
