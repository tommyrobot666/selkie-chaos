package lommie.selkiechaos.blocks;

import lommie.selkiechaos.items.ModComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class ChestBlock extends BaseEntityBlock {
    protected ChestBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new ChestBlockEntity(worldPosition, blockState);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (player.isCreative() && itemStack.has(ModComponents.SKIN_DATA)) {
            ((ChestBlockEntity) level.getBlockEntity(pos)).setSkinType(itemStack.get(ModComponents.SKIN_DATA).skinType());
            player.sendSystemMessage(Component.literal("set item inside to  ... ummmm.. its " + itemStack.get(ModComponents.SKIN_DATA).skinType().getId().toString() + " i think?"));
        }

        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        Entity entity = params.getOptionalParameter(LootContextParams.THIS_ENTITY);
        if (entity instanceof Player player){
            if (!params.getLevel().isClientSide()){
                player.sendSystemMessage(Component.translatable("block.message.selkie-chaos.mine_chest").withColor(TextColor.AQUA));
            }
        }
        return List.of(((ChestBlockEntity) params.getParameter(LootContextParams.BLOCK_ENTITY)).makeItem());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        switch (state.getValue(BlockStateProperties.HORIZONTAL_FACING)){
            case NORTH -> {
                return Block.box(2, 0, 5, 14, 4, 12);
            }
            case SOUTH -> {
                return Block.box(2, 0, 4, 14, 4, 11);
            }
            case EAST -> {
                return Block.box(4, 0, 2, 11, 4, 14);
            }
            case WEST -> {
                return Block.box(5, 0, 2, 12, 4, 14);
            }
        }
        return Block.box(2, 0, 5, 14, 4, 12);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.HORIZONTAL_FACING);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(BlockStateProperties.HORIZONTAL_FACING, context.getHorizontalDirection());
    }
}
