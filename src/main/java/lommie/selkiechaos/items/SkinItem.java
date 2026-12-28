package lommie.selkiechaos.items;

import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.skin.SkinData;
import lommie.selkiechaos.skin.SkinType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import java.util.Optional;

public class SkinItem extends BlockItem {
    public SkinItem(Properties p, SkinType skinType) {
        super(ModBlocks.SKIN_BLOCK,p.component(ModComponents.SKIN_DATA,new SkinData(Optional.empty(),skinType,skinType.defaultAdditionalData())));
    }
}
