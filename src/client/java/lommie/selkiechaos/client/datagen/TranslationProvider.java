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
    }
}
