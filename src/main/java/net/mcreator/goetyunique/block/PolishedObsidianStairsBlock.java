package net.mcreator.goetyunique.block;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.Blocks;

public class PolishedObsidianStairsBlock extends StairBlock {
	public PolishedObsidianStairsBlock() {
		super(() -> Blocks.AIR.defaultBlockState(), BlockBehaviour.Properties.of().strength(50f, 1200f).requiresCorrectToolForDrops());
	}

	@Override
	public float getExplosionResistance() {
		return 1200f;
	}

	@Override
	public boolean isRandomlyTicking(BlockState state) {
		return false;
	}
}