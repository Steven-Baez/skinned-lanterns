package me.stvrxboy.skinned_lanterns.core;

import me.stvrxboy.skinned_lanterns.core.registry.SLBlocks;
import me.stvrxboy.skinned_lanterns.core.registry.SLItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author Stvrxboy
 */
public class SkinnedLanterns implements ModInitializer {
	public static final String MOD_ID = "skinned_lanterns";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final CreativeModeTab SKINNED_TAB =
			FabricCreativeModeTab.builder()
					.title(Component.translatableWithFallback(
							"itemGroup.skinned_lanterns.skinned_tab",
							"Skinned Lanterns"
					))
					.icon(()-> new ItemStack(SLBlocks.PUFFERFISH_LANTERN_BLOCK))
					.displayItems((_, output) -> SLItems.addToTab(output))
					.build();

	@Override
	public void onInitialize() {
		LOGGER.info("Skinning your lanterns... :0");

		SLBlocks.initialize();

		Registry.register(
				BuiltInRegistries.CREATIVE_MODE_TAB,
				id("skinned_tab"),
				SKINNED_TAB
		);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}