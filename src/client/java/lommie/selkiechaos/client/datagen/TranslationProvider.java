package lommie.selkiechaos.client.datagen;

import lommie.selkiechaos.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class TranslationProvider extends FabricLanguageProvider {
    protected TranslationProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider rl, TranslationBuilder tb) {
        tb.add(ModItems.SEAL_SKIN, "Seal Skin");
        tb.add("item.lore.selkie-chaos.skin_owner","Owner: ");
        tb.add("item.message.selkie-chaos.skin_owner","The abandoned animal skin has found a new owner");
        tb.add("item.message.selkie-chaos.not_skin_owner","THIS IS NOT YOURS!");
        tb.add("group.selkie-chaos.tab","Selkie Chaos!");
        tb.add("block.message.selkie-chaos.mine_chest","The chest's lock has rusted away...");
        tb.add(ModItems.CHEST, "Animal Skin Chest");
    }
}
