package net.mcreator.goetyunique.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SlabBlock;

public class PolishedObsidianSlabBlock extends SlabBlock {
	public PolishedObsidianSlabBlock() {
		super(BlockBehaviour.Properties.of().strength(50f, 1200f).requiresCorrectToolForDrops());
	}
}