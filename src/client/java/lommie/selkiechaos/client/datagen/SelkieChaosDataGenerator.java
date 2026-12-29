package lommie.selkiechaos.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SelkieChaosDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator f) {
		FabricDataGenerator.Pack pack = f.createPack();
		pack.addProvider(ModelProvider::new);
		pack.addProvider(TranslationProvider::new);
	}
}
