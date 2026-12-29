package lommie.selkiechaos.client.blocks;

import lommie.selkiechaos.skin.SkinData;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;

public class SkinBlockEntityRenderState extends BlockEntityRenderState {
    private SkinData data;

    public void setData(SkinData data) {
        this.data = data;
    }

    public SkinData getData() {
        return data;
    }
}
