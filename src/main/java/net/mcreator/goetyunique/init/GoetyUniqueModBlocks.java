/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.goetyunique.block.SpikePatternChiseledPolishedObsidianLightBlock;
import net.mcreator.goetyunique.block.SnoutPatternChiseledPolishedObsidianLightBlock;
import net.mcreator.goetyunique.block.PolishedObsidianWallBlock;
import net.mcreator.goetyunique.block.PolishedObsidianStairsBlock;
import net.mcreator.goetyunique.block.PolishedObsidianSlabBlock;
import net.mcreator.goetyunique.block.PolishedObsidianBlock;
import net.mcreator.goetyunique.block.ObsidianBeaconBlock;
import net.mcreator.goetyunique.block.MonstrosityPatternChiseledPolishedObsidianLightBlock;
import net.mcreator.goetyunique.block.HungerPatternChiseledPolishedObsidianLightBlock;
import net.mcreator.goetyunique.block.HaloPatternChiseledPolishedObsidianLightBlock;
import net.mcreator.goetyunique.block.ChiseledPolishedObsidianLightBlock;
import net.mcreator.goetyunique.block.ChiseledPolishedObsidianBlock;
import net.mcreator.goetyunique.GoetyUniqueMod;

public class GoetyUniqueModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, GoetyUniqueMod.MODID);
	public static final RegistryObject<Block> POLISHED_OBSIDIAN = REGISTRY.register("polished_obsidian", PolishedObsidianBlock::new);
	public static final RegistryObject<Block> POLISHED_OBSIDIAN_STAIRS = REGISTRY.register("polished_obsidian_stairs", PolishedObsidianStairsBlock::new);
	public static final RegistryObject<Block> POLISHED_OBSIDIAN_SLAB = REGISTRY.register("polished_obsidian_slab", PolishedObsidianSlabBlock::new);
	public static final RegistryObject<Block> POLISHED_OBSIDIAN_WALL = REGISTRY.register("polished_obsidian_wall", PolishedObsidianWallBlock::new);
	public static final RegistryObject<Block> CHISELED_POLISHED_OBSIDIAN = REGISTRY.register("chiseled_polished_obsidian", ChiseledPolishedObsidianBlock::new);
	public static final RegistryObject<Block> OBSIDIAN_LIGHT = REGISTRY.register("obsidian_light", ChiseledPolishedObsidianLightBlock::new);
	public static final RegistryObject<Block> SNOUT_PATTERN_OBSIDIAN_LIGHT = REGISTRY.register("snout_pattern_obsidian_light", SnoutPatternChiseledPolishedObsidianLightBlock::new);
	public static final RegistryObject<Block> HUNGER_PATTERN_OBSIDIAN_LIGHT = REGISTRY.register("hunger_pattern_obsidian_light", HungerPatternChiseledPolishedObsidianLightBlock::new);
	public static final RegistryObject<Block> SPIKE_PATTERN_OBSIDIAN_LIGHT = REGISTRY.register("spike_pattern_obsidian_light", SpikePatternChiseledPolishedObsidianLightBlock::new);
	public static final RegistryObject<Block> MONSTROSITY_PATTERN_OBSIDIAN_LIGHT = REGISTRY.register("monstrosity_pattern_obsidian_light", MonstrosityPatternChiseledPolishedObsidianLightBlock::new);
	public static final RegistryObject<Block> HALO_PATTERN_OBSIDIAN_LIGHT = REGISTRY.register("halo_pattern_obsidian_light", HaloPatternChiseledPolishedObsidianLightBlock::new);
	public static final RegistryObject<Block> OBSIDIAN_BEACON = REGISTRY.register("obsidian_beacon", ObsidianBeaconBlock::new);
	// Start of user code block custom blocks
	// End of user code block custom blocks
}