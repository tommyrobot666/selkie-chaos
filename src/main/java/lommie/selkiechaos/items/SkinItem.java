package lommie.selkiechaos.items;

import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.skin.SkinContainer;
import lommie.selkiechaos.skin.SkinData;
import lommie.selkiechaos.skin.SkinType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class SkinItem extends BlockItem {
    private final SkinType skinType;

    public SkinItem(Properties p, SkinType skinType) {
        super(ModBlocks.SKIN_BLOCK,p.component(ModComponents.SKIN_DATA,new SkinData(Optional.empty(),skinType,skinType.additionalData())).stacksTo(1));
        this.skinType = skinType;
    }

    public static ItemStack makeItem(SkinData data, Component playerName, ItemStack stack) {
        if (!playerName.getString(1).isEmpty()) {
            stack.set(DataComponents.LORE, new ItemLore(List.of(
                    Component.translatable("item.lore.selkie-chaos.skin_owner").append(playerName)
            )));
        }
        stack.set(ModComponents.SKIN_DATA,data);
        return stack;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        // TODO only allow wearing skin when player uuid equals
        ItemStack stack = player.getItemInHand(hand);
        SkinData skinData = stack.get(ModComponents.SKIN_DATA);
        assert skinData != null;
        Optional<UUID> owner = skinData.player();
        if (owner.isEmpty()){
            // not claimed
            stack = makeItem(skinData.withOwner(player.getUUID()),player.getDisplayName(),stack);
            if (level.isClientSide()) {
                player.sendSystemMessage(
                        Component.translatable("item.message.selkie-chaos.skin_owner").withColor(TextColor.GREEN)
                );
            }
            level.playSound(null,player, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS);
        } else if (owner.get().equals(player.getUUID())) {
            // player owns skin
            SkinContainer skinContainer = ((SkinContainer) player);
            SkinData oldSkin = skinContainer.selkie_chaos$equipSkin(skinData);
            if (oldSkin != null){
                ItemStack newStack = oldSkin.skinType().assocatedItem().getDefaultInstance();
                newStack = makeItem(oldSkin,player.getDisplayName(),newStack);
                player.addItem(newStack);
            }
            stack.shrink(1);
            level.playSound(null,player, SoundEvents.ARMOR_EQUIP_GENERIC, SoundSource.PLAYERS);
        } else {
            // someone else owns skin
            if (level.isClientSide()) {
                player.sendSystemMessage(
                        Component.translatable("item.message.selkie-chaos.not_skin_owner").withColor(TextColor.RED)
                );
            }
            level.playSound(null,player, SoundEvents.ARMADILLO_HURT, SoundSource.PLAYERS);
        }

        return InteractionResult.CONSUME;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        assert context.getPlayer() != null;
        if (context.getPlayer().isCrouching()) {
            return super.useOn(context);
        } else {
            return use(context.getLevel(),context.getPlayer(),context.getHand());
        }
    }

    @Override
    public ItemStack getDefaultInstance() {
        ItemStack stack = super.getDefaultInstance();
        stack.set(ModComponents.SKIN_DATA,new SkinData(Optional.empty(),skinType,skinType.additionalData()));
        return stack;
    }
}
