package lommie.selkiechaos.items;

import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.skin.SkinContainer;
import lommie.selkiechaos.skin.SkinData;
import lommie.selkiechaos.skin.SkinType;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class SkinItem extends BlockItem {
    public SkinItem(Properties p, SkinType skinType) {
        super(ModBlocks.SKIN_BLOCK,p.component(ModComponents.SKIN_DATA,new SkinData(Optional.empty(),skinType,skinType.defaultAdditionalData())));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        // TODO only allow wearing skin when player uuid equals
        ItemStack stack = player.getItemInHand(hand);
        SkinContainer skinContainer = ((SkinContainer) player);
        SkinData oldSkin = skinContainer.selkie_chaos$equipSkin(stack.get(ModComponents.SKIN_DATA));
        if (oldSkin != null){
            ItemStack newStack = oldSkin.skinType().assocatedItem().getDefaultInstance();
            newStack.set(ModComponents.SKIN_DATA,oldSkin);
            player.addItem(newStack);
        }

        return InteractionResult.CONSUME;
    }
}
