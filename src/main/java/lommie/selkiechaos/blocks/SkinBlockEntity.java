package lommie.selkiechaos.blocks;

import lommie.selkiechaos.items.ModComponents;
import lommie.selkiechaos.items.SkinItem;
import lommie.selkiechaos.skin.ModSkinTypes;
import lommie.selkiechaos.skin.SkinData;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.List;
import java.util.Optional;

public class SkinBlockEntity extends BlockEntity {
    private SkinData data = new SkinData(Optional.empty(), ModSkinTypes.SEAL,Optional.empty());
    private Component playerName = Component.empty();

    public SkinBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlocks.SKIN_ENTITY, worldPosition, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        output.store("skin",SkinData.CODEC,data);
        output.store("player", ComponentSerialization.CODEC, playerName);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        data = input.read("skin",SkinData.CODEC).orElseThrow();
        playerName = input.read("player",ComponentSerialization.CODEC).orElseThrow();
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter components) {
        super.applyImplicitComponents(components);
        data = components.get(ModComponents.SKIN_DATA);
        ItemLore lore = components.get(DataComponents.LORE);
        if (lore != null && !lore.lines().isEmpty() && !lore.lines().getFirst().getSiblings().isEmpty()){
            playerName = lore.lines().getFirst().getSiblings().getFirst();
        }
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        components.set(ModComponents.SKIN_DATA,data);
        if (!playerName.getString(1).isEmpty()) {
            components.set(DataComponents.LORE, new ItemLore(List.of(
                    Component.translatable("item.lore.selkie-chaos.skin_owner").append(playerName)
            )));
        }
    }

    public SkinData getSkinData(){
        return data;
    }

    public ItemStack makeItem() {
        return SkinItem.makeItem(data,playerName,data.skinType().assocatedItem().getDefaultInstance());
    }

    public Component getPlayerName() {
        return playerName;
    }
}
