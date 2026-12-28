package lommie.selkiechaos.mixin;

import lommie.selkiechaos.skin.Power;
import lommie.selkiechaos.skin.SkinContainer;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(Player.class)
public class PlayerMixin implements SkinContainer {
    @Unique
    SkinData selkie_chaos$equippedSkin;
    @Unique
    List<Power> selkie_chaos$powers = List.of();

    @Unique
    @Override
    public SkinData selkie_chaos$equipSkin(SkinData newSkin){
        SkinData oldSkin = selkie_chaos$equippedSkin;
        selkie_chaos$equippedSkin = newSkin;
        selkie_chaos$powers = newSkin.getPowers();
        return oldSkin;
    }

    @Unique
    @Override
    public List<Power> selkie_chaos$getPowers() {
        return selkie_chaos$powers;
    }

}
