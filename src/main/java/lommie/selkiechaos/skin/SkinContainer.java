package lommie.selkiechaos.skin;

import org.spongepowered.asm.mixin.Unique;

import java.util.List;

public interface SkinContainer {
    @Unique
    SkinData selkie_chaos$equipSkin(SkinData newSkin);

    @Unique
    List<Power> selkie_chaos$getPowers();
}
