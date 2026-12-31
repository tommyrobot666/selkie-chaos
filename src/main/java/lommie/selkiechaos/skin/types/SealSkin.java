package lommie.selkiechaos.skin.types;

import lommie.selkiechaos.items.ModItems;
import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.Power;
import lommie.selkiechaos.skin.SkinType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;

import java.util.List;
import java.util.Optional;

public class SealSkin extends SkinType {
    public static String SPOTS_KEY = "spots";

    public SealSkin(Identifier id) {
        super(id);
    }

    @Override
    public List<Power> getPowers(Optional<CompoundTag> additionalData) {
        return List.of(ModPowers.BREATH_UNDERWATER,
                ModPowers.MORE_SWIM_SPEED,
                ModPowers.UNDERWATER_VISION,
                ModPowers.UNDERWATER_MINING);
    }

    @Override
    public Optional<CompoundTag> additionalData() {
        CompoundTag tag = new CompoundTag();
        if (RandomSource.create().nextBoolean()){
            tag.putBoolean(SPOTS_KEY,true);
        } else {
            tag.putBoolean(SPOTS_KEY,false);
        }
        return Optional.of(tag);
    }

    @Override
    public Item assocatedItem() {
        return ModItems.SEAL_SKIN;
    }

    @Override
    public String getSkinLooksVariant(Optional<CompoundTag> additionalData) {
        if (additionalData.orElseThrow().getBoolean(SPOTS_KEY).orElseThrow()){
            return "spotted_";
        }
        return "";
    }
}
