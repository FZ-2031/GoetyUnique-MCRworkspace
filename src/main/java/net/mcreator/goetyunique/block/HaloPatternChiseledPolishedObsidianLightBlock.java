package net.mcreator.goetyunique.block;

import org.checkerframework.checker.units.qual.s;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;

public class HaloPatternChiseledPolishedObsidianLightBlock extends Block {
	public HaloPatternChiseledPolishedObsidianLightBlock() {
		super(BlockBehaviour.Properties.of().strength(50f, 1200f).lightLevel(s -> 12).requiresCorrectToolForDrops());
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 15;
	}
}