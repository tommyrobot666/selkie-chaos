package lommie.selkiechaos.client.mixin;

import lommie.selkiechaos.skin.Power;
import lommie.selkiechaos.skin.SkinContainer;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.List;

@Mixin(HumanoidRenderState.class)
public class HumanoidRenderStateMixin implements SkinContainer {
    @Unique
    SkinData selkie_chaos$skinData;

    /// if newSkin == null, getSkinData. if newSkin != null setSkinData
    @Override
    public SkinData selkie_chaos$equipSkin(SkinData newSkin) {
        if (newSkin == null){
            return selkie_chaos$skinData;
        } else {
            selkie_chaos$skinData = newSkin;
            return newSkin;
        }
    }

    @Override
    public List<Power> selkie_chaos$getPowers() {
        throw new RuntimeException("u don't need this value");
    }
}
