package lommie.selkiechaos;

import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.items.ModComponents;
import lommie.selkiechaos.items.ModItems;
import lommie.selkiechaos.skin.ModSkinTypes;
import lommie.selkiechaos.skin.SkinType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SelkieChaos implements ModInitializer {
	public static final String MOD_ID = "selkie-chaos";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final ResourceKey<Registry<SkinType>> SKIN_TYPES_KEY = ResourceKey.createRegistryKey(id("skin_types"));
	public static final Registry<SkinType> SKIN_TYPES = FabricRegistryBuilder.create(SKIN_TYPES_KEY).buildAndRegister();

	@Override
	public void onInitialize() {
		ModBlocks.init();
		ModComponents.init();
		ModItems.init();
		ModSkinTypes.init();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
