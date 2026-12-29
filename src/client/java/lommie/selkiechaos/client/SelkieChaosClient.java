package lommie.selkiechaos.client;

import lommie.selkiechaos.blocks.ModBlocks;
import lommie.selkiechaos.client.blocks.SkinBlockEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.WritableRegistry;

public class SelkieChaosClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlocks.SKIN_ENTITY, SkinBlockEntityRenderer::new);
	}
}