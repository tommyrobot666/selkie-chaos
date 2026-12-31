package lommie.selkiechaos.blocks;

import lommie.selkiechaos.skin.ModSkinTypes;
import lommie.selkiechaos.skin.SkinType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class ChestBlockEntity extends BlockEntity {
    private SkinType skinType = ModSkinTypes.SEAL;

    public ChestBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlocks.CHEST_ENTITY, worldPosition, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.store("item_inside",SkinType.CODEC,skinType);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        skinType = input.read("item_inside",SkinType.CODEC).orElseThrow();
    }

    public void setSkinType(SkinType skinType) {
        this.skinType = skinType;
    }

    public ItemStack makeItem() {
        return skinType.assocatedItem().getDefaultInstance();
    }
}
