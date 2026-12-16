package me.stvrxboy.skinned_lanterns.core.registry;

import me.stvrxboy.skinned_lanterns.common.block.FaceableSLBlock;
import me.stvrxboy.skinned_lanterns.common.block.SLBlock;
import me.stvrxboy.skinned_lanterns.core.SkinnedLanterns;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

/**
 * @author Stvrxboy
 */
public class SLBlocks {
    public static final Block PUFFERFISH_LANTERN_BLOCK = register("pufferfish", FaceableSLBlock::new);
    public static final Block PUFFERFISH_SOUL_LANTERN_BLOCK = register("pufferfish_soul", FaceableSLBlock::new);
    public static final Block ZOMBIE_LANTERN_BLOCK = register("zombie", FaceableSLBlock::new);
    public static final Block ZOMBIE_SOUL_LANTERN_BLOCK = register("zombie_soul", FaceableSLBlock::new);
    public static final Block CREEPER_LANTERN_BLOCK = register("creeper", FaceableSLBlock::new);
    public static final Block CREEPER_SOUL_LANTERN_BLOCK = register("creeper_soul", FaceableSLBlock::new);
    public static final Block SKELETON_LANTERN_BLOCK = register("skeleton", FaceableSLBlock::new);
    public static final Block SKELETON_SOUL_LANTERN_BLOCK = register("skeleton_soul", FaceableSLBlock::new);
    public static final Block WITHER_SKELETON_LANTERN_BLOCK = register("wither_skeleton", FaceableSLBlock::new);
    public static final Block WITHER_SKELETON_SOUL_LANTERN_BLOCK = register("wither_skeleton_soul", FaceableSLBlock::new);
    public static final Block BEE_LANTERN_BLOCK = register("bee", FaceableSLBlock::new);
    public static final Block BEE_SOUL_LANTERN_BLOCK = register("bee_soul", FaceableSLBlock::new);
    public static final Block JACK_O_LANTERN_LANTERN_BLOCK = register("jack_o_lantern", FaceableSLBlock::new);
    public static final Block JACK_O_LANTERN_SOUL_LANTERN_BLOCK = register("jack_o_lantern_soul", FaceableSLBlock::new);
    public static final Block PAPER_WHITE_LANTERN_BLOCK = register("paper_white", FaceableSLBlock::new);
    public static final Block PAPER_WHITE_SOUL_LANTERN_BLOCK = register("paper_white_soul", FaceableSLBlock::new);
    public static final Block GHOST_LANTERN_BLOCK = register("ghost", FaceableSLBlock::new);
    public static final Block GHOST_SOUL_LANTERN_BLOCK = register("ghost_soul", FaceableSLBlock::new);
    public static final Block BLINKY_LANTERN_BLOCK = register("blinky", FaceableSLBlock::new);
    public static final Block BLINKY_SOUL_LANTERN_BLOCK = register("blinky_soul", FaceableSLBlock::new);
    public static final Block PINKY_LANTERN_BLOCK = register("pinky", FaceableSLBlock::new);
    public static final Block PINKY_SOUL_LANTERN_BLOCK = register("pinky_soul", FaceableSLBlock::new);
    public static final Block INKY_LANTERN_BLOCK = register("inky", FaceableSLBlock::new);
    public static final Block INKY_SOUL_LANTERN_BLOCK = register("inky_soul", FaceableSLBlock::new);
    public static final Block CLYDE_LANTERN_BLOCK = register("clyde", FaceableSLBlock::new);
    public static final Block CLYDE_SOUL_LANTERN_BLOCK = register("clyde_soul", FaceableSLBlock::new);
    public static final Block PACMAN_LANTERN_BLOCK = register("pacman", FaceableSLBlock::new);
    public static final Block PACMAN_SOUL_LANTERN_BLOCK = register("pacman_soul", FaceableSLBlock::new);
    public static final Block GUARDIAN_LANTERN_BLOCK = register("guardian", FaceableSLBlock::new);
    public static final Block GUARDIAN_SOUL_LANTERN_BLOCK = register("guardian_soul", FaceableSLBlock::new);
    public static final Block PAPER_YELLOW_LANTERN_BLOCK = register("paper_yellow", SLBlock::new);
    public static final Block PAPER_YELLOW_SOUL_LANTERN_BLOCK = register("paper_yellow_soul", SLBlock::new);
    public static final Block PAPER_ORANGE_LANTERN_BLOCK = register("paper_orange", SLBlock::new);
    public static final Block PAPER_ORANGE_SOUL_LANTERN_BLOCK = register("paper_orange_soul", SLBlock::new);
    public static final Block PAPER_BLUE_LANTERN_BLOCK = register("paper_blue", SLBlock::new);
    public static final Block PAPER_BLUE_SOUL_LANTERN_BLOCK = register("paper_blue_soul", SLBlock::new);
    public static final Block PAPER_LIGHT_BLUE_LANTERN_BLOCK = register("paper_light_blue", SLBlock::new);
    public static final Block PAPER_LIGHT_BLUE_SOUL_LANTERN_BLOCK = register("paper_light_blue_soul", SLBlock::new);
    public static final Block PAPER_CYAN_LANTERN_BLOCK = register("paper_cyan", SLBlock::new);
    public static final Block PAPER_CYAN_SOUL_LANTERN_BLOCK = register("paper_cyan_soul", SLBlock::new);
    public static final Block PAPER_LIME_LANTERN_BLOCK = register("paper_lime", SLBlock::new);
    public static final Block PAPER_LIME_SOUL_LANTERN_BLOCK = register("paper_lime_soul", SLBlock::new);
    public static final Block PAPER_GREEN_LANTERN_BLOCK = register("paper_green", SLBlock::new);
    public static final Block PAPER_GREEN_SOUL_LANTERN_BLOCK = register("paper_green_soul", SLBlock::new);
    public static final Block PAPER_LANTERN_BLOCK = register("paper", SLBlock::new);
    public static final Block PAPER_SOUL_LANTERN_BLOCK = register("paper_soul", SLBlock::new);
    public static final Block PAPER_PINK_LANTERN_BLOCK = register("paper_pink", SLBlock::new);
    public static final Block PAPER_PINK_SOUL_LANTERN_BLOCK = register("paper_pink_soul", SLBlock::new);
    public static final Block PAPER_BROWN_LANTERN_BLOCK = register("paper_brown", SLBlock::new);
    public static final Block PAPER_BROWN_SOUL_LANTERN_BLOCK = register("paper_brown_soul", SLBlock::new);
    public static final Block PAPER_BLACK_LANTERN_BLOCK = register("paper_black", SLBlock::new);
    public static final Block PAPER_BLACK_SOUL_LANTERN_BLOCK = register("paper_black_soul", SLBlock::new);
    public static final Block PAPER_GRAY_LANTERN_BLOCK = register("paper_gray", SLBlock::new);
    public static final Block PAPER_GRAY_SOUL_LANTERN_BLOCK = register("paper_gray_soul", SLBlock::new);
    public static final Block PAPER_LIGHT_GRAY_LANTERN_BLOCK = register("paper_light_gray", SLBlock::new);
    public static final Block PAPER_LIGHT_GRAY_SOUL_LANTERN_BLOCK = register("paper_light_gray_soul", SLBlock::new);
    public static final Block PAPER_MAGENTA_LANTERN_BLOCK = register("paper_magenta", SLBlock::new);
    public static final Block PAPER_MAGENTA_SOUL_LANTERN_BLOCK = register("paper_magenta_soul", SLBlock::new);
    public static final Block PAPER_PURPLE_LANTERN_BLOCK = register("paper_purple", SLBlock::new);
    public static final Block PAPER_PURPLE_SOUL_LANTERN_BLOCK = register("paper_purple_soul", SLBlock::new);

    public static final Block ORNAMENT_RED_LANTERN_BLOCK = register("ornament_red", SLBlock::new);
    public static final Block ORNAMENT_RED_SOUL_LANTERN_BLOCK = register("ornament_red_soul", SLBlock::new);
    public static final Block ORNAMENT_BLUE_LANTERN_BLOCK = register("ornament_blue", SLBlock::new);
    public static final Block ORNAMENT_BLUE_SOUL_LANTERN_BLOCK = register("ornament_blue_soul", SLBlock::new);
    public static final Block ORNAMENT_PURPLE_LANTERN_BLOCK = register("ornament_purple", SLBlock::new);
    public static final Block ORNAMENT_PURPLE_SOUL_LANTERN_BLOCK = register("ornament_purple_soul", SLBlock::new);
    public static final Block ORNAMENT_LIME_LANTERN_BLOCK = register("ornament_lime", SLBlock::new);
    public static final Block ORNAMENT_LIME_SOUL_LANTERN_BLOCK = register("ornament_lime_soul", SLBlock::new);
    public static final Block ORNAMENT_MAGENTA_LANTERN_BLOCK = register("ornament_magenta", SLBlock::new);
    public static final Block ORNAMENT_MAGENTA_SOUL_LANTERN_BLOCK = register("ornament_magenta_soul", SLBlock::new);
    public static final Block ORNAMENT_YELLOW_LANTERN_BLOCK = register("ornament_yellow", SLBlock::new);
    public static final Block ORNAMENT_YELLOW_SOUL_LANTERN_BLOCK = register("ornament_yellow_soul", SLBlock::new);
    public static final Block ORNAMENT_GREEN_LANTERN_BLOCK = register("ornament_green", SLBlock::new);
    public static final Block ORNAMENT_GREEN_SOUL_LANTERN_BLOCK = register("ornament_green_soul", SLBlock::new);
    public static final Block ORNAMENT_LIGHT_BLUE_LANTERN_BLOCK = register("ornament_light_blue", SLBlock::new);
    public static final Block ORNAMENT_LIGHT_BLUE_SOUL_LANTERN_BLOCK = register("ornament_light_blue_soul", SLBlock::new);
    public static final Block ORNAMENT_CYAN_LANTERN_BLOCK = register("ornament_cyan", SLBlock::new);
    public static final Block ORNAMENT_CYAN_SOUL_LANTERN_BLOCK = register("ornament_cyan_soul", SLBlock::new);
    public static final Block ORNAMENT_PINK_LANTERN_BLOCK = register("ornament_pink", SLBlock::new);
    public static final Block ORNAMENT_PINK_SOUL_LANTERN_BLOCK = register("ornament_pink_soul", SLBlock::new);
    public static final Block ORNAMENT_ORANGE_LANTERN_BLOCK = register("ornament_orange", SLBlock::new);
    public static final Block ORNAMENT_ORANGE_SOUL_LANTERN_BLOCK = register("ornament_orange_soul", SLBlock::new);
    public static final Block ORNAMENT_BROWN_LANTERN_BLOCK = register("ornament_brown", SLBlock::new);
    public static final Block ORNAMENT_BROWN_SOUL_LANTERN_BLOCK = register("ornament_brown_soul", SLBlock::new);
    public static final Block ORNAMENT_BLACK_LANTERN_BLOCK = register("ornament_black", SLBlock::new);
    public static final Block ORNAMENT_BLACK_SOUL_LANTERN_BLOCK = register("ornament_black_soul", SLBlock::new);
    public static final Block ORNAMENT_WHITE_LANTERN_BLOCK = register("ornament_white", SLBlock::new);
    public static final Block ORNAMENT_WHITE_SOUL_LANTERN_BLOCK = register("ornament_white_soul", SLBlock::new);
    public static final Block ORNAMENT_GRAY_LANTERN_BLOCK = register("ornament_gray", SLBlock::new);
    public static final Block ORNAMENT_GRAY_SOUL_LANTERN_BLOCK = register("ornament_gray_soul", SLBlock::new);
    public static final Block ORNAMENT_LIGHT_GRAY_LANTERN_BLOCK = register("ornament_light_gray", SLBlock::new);
    public static final Block ORNAMENT_LIGHT_GRAY_SOUL_LANTERN_BLOCK = register("ornament_light_gray_soul", SLBlock::new);
    public static final Block PRESENT_GREEN_LANTERN_BLOCK = register("present_green", SLBlock::new);
    public static final Block PRESENT_GREEN_SOUL_LANTERN_BLOCK = register("present_green_soul", SLBlock::new);
    public static final Block PRESENT_RED_LANTERN_BLOCK = register("present_red", SLBlock::new);
    public static final Block PRESENT_RED_SOUL_LANTERN_BLOCK = register("present_red_soul", SLBlock::new);
    public static final Block SNOWMAN_LANTERN_BLOCK = register("snowman", FaceableSLBlock::new);
    public static final Block SNOWMAN_SOUL_LANTERN_BLOCK = register("snowman_soul", FaceableSLBlock::new);

    public static final Block HONEY_LANTERN_BLOCK = register("honey", SLBlock::new);
    public static final Block HONEY_SOUL_LANTERN_BLOCK = register("honey_soul", SLBlock::new);
    public static final Block SLIME_LANTERN_BLOCK = register("slime", FaceableSLBlock::new);
    public static final Block SLIME_SOUL_LANTERN_BLOCK = register("slime_soul", FaceableSLBlock::new);

    private static Block register(String path, Function<BlockBehaviour.Properties, Block> factory) {
        Identifier id = SkinnedLanterns.id(path + "_lantern_block");

        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
        Block template = path.contains("soul") ? Blocks.SOUL_LANTERN : Blocks.LANTERN;
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.ofFullCopy(template).setId(key);

        Block block = Registry.register(
                BuiltInRegistries.BLOCK,
                key,
                factory.apply(properties)
        );

        SLItems.registerBlockItem(id, block);

        return block;
    }

    public static void initialize() {}
}