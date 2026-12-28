package lommie.selkiechaos.skin.types;

import lommie.selkiechaos.skin.ModPowers;
import lommie.selkiechaos.skin.Power;
import lommie.selkiechaos.skin.SkinType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Optional;

public class SealSkin extends SkinType {
    public SealSkin(Identifier id) {
        super(id);
    }

    @Override
    public List<Power> getPowers(Optional<CompoundTag> additionalData) {
        return List.of(ModPowers.BREATH_UNDERWATER);
    }

    @Override
    public Optional<CompoundTag> defaultAdditionalData() {
        return Optional.empty();
    }
}
