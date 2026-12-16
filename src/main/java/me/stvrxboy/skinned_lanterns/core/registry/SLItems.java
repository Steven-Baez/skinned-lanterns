package me.stvrxboy.skinned_lanterns.core.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Stvrxboy
 */
public final class SLItems {
    private static final List<BlockItem> LANTERNS = new ArrayList<>();

    private SLItems() {}

    static void registerBlockItem(Identifier id, Block block) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);

        Item.Properties properties = new Item.Properties()
                .setId(key)
                .useBlockDescriptionPrefix();

        BlockItem item = Registry.register(
                BuiltInRegistries.ITEM,
                key,
                new BlockItem(block, properties)
        );

        LANTERNS.add(item);
    }

    public static void addToTab(CreativeModeTab.Output output) {
        LANTERNS.forEach(output::accept);
    }
}