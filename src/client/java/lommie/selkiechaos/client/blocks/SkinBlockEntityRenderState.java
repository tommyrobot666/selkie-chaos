package lommie.selkiechaos.client.blocks;

import lommie.selkiechaos.skin.SkinData;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.network.chat.Component;

public class SkinBlockEntityRenderState extends BlockEntityRenderState {
    private SkinData data;
    private Component playerName;

    public void setData(SkinData data) {
        this.data = data;
    }

    public SkinData getData() {
        return data;
    }

    public void setPlayerName(Component playerName) {
        this.playerName = playerName;
    }

    public Component getPlayerName() {
        return playerName;
    }
}
