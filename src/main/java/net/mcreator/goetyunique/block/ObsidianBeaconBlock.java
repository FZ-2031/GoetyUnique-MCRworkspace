package net.mcreator.goetyunique.block;

import net.minecraft.world.Containers;
import org.checkerframework.checker.units.qual.s;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.RandomSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.procedures.ObsidianBeaconTickProcedure;
import net.mcreator.goetyunique.procedures.OBSBMaterialsProcedure;
import net.mcreator.goetyunique.block.entity.ObsidianBeaconBlockEntity;

import java.util.LinkedHashMap;
import java.util.Map;

public class ObsidianBeaconBlock extends Block implements EntityBlock {

	public enum Part implements StringRepresentable {
		CORE("core"),
		EDGE_N("edge_n"), EDGE_S("edge_s"), EDGE_E("edge_e"), EDGE_W("edge_w"),
		CORNER_NE("corner_ne"), CORNER_NW("corner_nw"), CORNER_SE("corner_se"), CORNER_SW("corner_sw"),
		EDGE_N_2("edge_n_2"), EDGE_S_2("edge_s_2"), EDGE_E_2("edge_e_2"), EDGE_W_2("edge_w_2"),
		CORNER_NE_2("corner_ne_2"), CORNER_NW_2("corner_nw_2"), CORNER_SE_2("corner_se_2"), CORNER_SW_2("corner_sw_2"),
		CENTER_2("center_2"), TOP("top");

		private final String name;

		Part(String name) {
			this.name = name;
		}

		@Override
		public String getSerializedName() {
			return this.name;
		}
	}

	public static final EnumProperty<Part> PART = EnumProperty.create("part", Part.class);

	// 部件布局：相对核心的偏移 -> 部件状态（生成与清理共用）
	public static final Map<BlockPos, Part> PART_LAYOUT;
	private static final Map<Part, VoxelShape> SHAPES;

	static {
		Map<BlockPos, Part> layout = new LinkedHashMap<>();
		layout.put(new BlockPos(0, 1, 0), Part.CENTER_2);
		layout.put(new BlockPos(0, 2, 0), Part.TOP);
		layout.put(new BlockPos(0, 0, -1), Part.EDGE_N);
		layout.put(new BlockPos(0, 0, 1), Part.EDGE_S);
		layout.put(new BlockPos(-1, 0, 0), Part.EDGE_W);
		layout.put(new BlockPos(1, 0, 0), Part.EDGE_E);
		layout.put(new BlockPos(1, 0, -1), Part.CORNER_NE);
		layout.put(new BlockPos(-1, 0, -1), Part.CORNER_NW);
		layout.put(new BlockPos(1, 0, 1), Part.CORNER_SE);
		layout.put(new BlockPos(-1, 0, 1), Part.CORNER_SW);
		layout.put(new BlockPos(0, 1, -1), Part.EDGE_N_2);
		layout.put(new BlockPos(0, 1, 1), Part.EDGE_S_2);
		layout.put(new BlockPos(-1, 1, 0), Part.EDGE_W_2);
		layout.put(new BlockPos(1, 1, 0), Part.EDGE_E_2);
		layout.put(new BlockPos(1, 1, -1), Part.CORNER_NE_2);
		layout.put(new BlockPos(-1, 1, -1), Part.CORNER_NW_2);
		layout.put(new BlockPos(1, 1, 1), Part.CORNER_SE_2);
		layout.put(new BlockPos(-1, 1, 1), Part.CORNER_SW_2);
		PART_LAYOUT = java.util.Collections.unmodifiableMap(layout);

		Map<Part, VoxelShape> shapes = new LinkedHashMap<>();
		// 第一层（Y 0~16）：核心完整，四边占贴核心的半格，四角 4x4x16 柱贴内角
		shapes.put(Part.CORE, Block.box(0, 0, 0, 16, 16, 16));
		shapes.put(Part.EDGE_N, Block.box(0, 0, 8, 16, 16, 16));
		shapes.put(Part.EDGE_S, Block.box(0, 0, 0, 16, 16, 8));
		shapes.put(Part.EDGE_W, Block.box(8, 0, 0, 16, 16, 16));
		shapes.put(Part.EDGE_E, Block.box(0, 0, 0, 8, 16, 16));
		shapes.put(Part.CORNER_NE, Block.box(0, 0, 12, 4, 16, 16));
		shapes.put(Part.CORNER_NW, Block.box(12, 0, 12, 16, 16, 16));
		shapes.put(Part.CORNER_SE, Block.box(0, 0, 0, 4, 16, 4));
		shapes.put(Part.CORNER_SW, Block.box(12, 0, 0, 16, 16, 4));
		// 第二层（Y 0~8）：中间完整，四边四角半高
		shapes.put(Part.CENTER_2, Block.box(0, 0, 0, 16, 16, 16));
		shapes.put(Part.EDGE_N_2, Block.box(0, 0, 8, 16, 8, 16));
		shapes.put(Part.EDGE_S_2, Block.box(0, 0, 0, 16, 8, 8));
		shapes.put(Part.EDGE_W_2, Block.box(8, 0, 0, 16, 8, 16));
		shapes.put(Part.EDGE_E_2, Block.box(0, 0, 0, 8, 8, 16));
		shapes.put(Part.CORNER_NE_2, Block.box(0, 0, 12, 4, 8, 16));
		shapes.put(Part.CORNER_NW_2, Block.box(12, 0, 12, 16, 8, 16));
		shapes.put(Part.CORNER_SE_2, Block.box(0, 0, 0, 4, 8, 4));
		shapes.put(Part.CORNER_SW_2, Block.box(12, 0, 0, 16, 8, 4));
		// 第三层（Y 0~8）：下半砖
		shapes.put(Part.TOP, Block.box(0, 0, 0, 16, 8, 16));
		SHAPES = java.util.Collections.unmodifiableMap(shapes);
	}

	public ObsidianBeaconBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.NETHERITE_BLOCK).strength(50f, 1200f).lightLevel(s -> 15).noOcclusion().hasPostProcess((bs, br, bp) -> true).emissiveRendering((bs, br, bp) -> true)
				.isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(PART, Part.CORE));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(PART);
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.INVISIBLE;
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	// 准星/选择框用：只有核心可选，部件完全穿透
	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return state.getValue(PART) == Part.CORE ? Shapes.block() : Shapes.empty();
	}

	// 碰撞用：核心+部件各自的实体盒
	@Override
	public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return SHAPES.get(state.getValue(PART));
	}

	@Override
public void onPlace(BlockState blockstate, Level world, BlockPos pos, BlockState oldState, boolean moving) {
	super.onPlace(blockstate, world, pos, oldState, moving);
	if (blockstate.getValue(PART) == Part.CORE && !world.isClientSide()) {
		spawnParts(world, pos);
		world.scheduleTick(pos, this, 1);
	}
}

	@Override
	public void tick(BlockState blockstate, ServerLevel world, BlockPos pos, RandomSource random) {
		super.tick(blockstate, world, pos, random);
		if (blockstate.getValue(PART) != Part.CORE)
			return;
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		ObsidianBeaconTickProcedure.execute(world, x, y, z);
		world.scheduleTick(pos, this, 1);
	}

	@Override
	public InteractionResult use(BlockState blockstate, Level world, BlockPos pos, Player entity, InteractionHand hand, BlockHitResult hit) {
		super.use(blockstate, world, pos, entity, hand, hit);
		int x = pos.getX();
		int y = pos.getY();
		int z = pos.getZ();
		OBSBMaterialsProcedure.execute(world, x, y, z, entity);
		return InteractionResult.SUCCESS;
	}

	@Override
	public MenuProvider getMenuProvider(BlockState state, Level worldIn, BlockPos pos) {
		BlockEntity tileEntity = worldIn.getBlockEntity(pos);
		return tileEntity instanceof MenuProvider menuProvider ? menuProvider : null;
	}

	@Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
	      return state.getValue(PART) == Part.CORE ? net.mcreator.goetyunique.blockentity.OBSBBlockEntityFactory.create(pos, state) : null;
    }


	@Override
	public boolean triggerEvent(BlockState state, Level world, BlockPos pos, int eventID, int eventParam) {
		super.triggerEvent(state, world, pos, eventID, eventParam);
		BlockEntity blockEntity = world.getBlockEntity(pos);
		return blockEntity != null && blockEntity.triggerEvent(eventID, eventParam);
	}

	@Override
	public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {
		if (state.getBlock() != newState.getBlock()) {
			if (state.getValue(PART) == Part.CORE) {
				BlockEntity blockEntity = world.getBlockEntity(pos);
				if (blockEntity instanceof ObsidianBeaconBlockEntity be) {
					Containers.dropContents(world, pos, be);
					world.updateNeighbourForOutputSignal(pos, this);
				}
				// 核心被拆时清除所有部件
				for (BlockPos off : PART_LAYOUT.keySet()) {
					BlockPos p = pos.offset(off.getX(), off.getY(), off.getZ());
					if (world.getBlockState(p).getBlock() == this)
						world.removeBlock(p, false);
				}
			}
			super.onRemove(state, world, pos, newState, isMoving);
		}
	}
	

	// 核心放置时生成全部部件
	public void spawnParts(Level world, BlockPos corePos) {
		for (Map.Entry<BlockPos, Part> e : PART_LAYOUT.entrySet()) {
			BlockPos p = corePos.offset(e.getKey().getX(), e.getKey().getY(), e.getKey().getZ());
			if (world.getBlockState(p).canBeReplaced())
				world.setBlock(p, defaultBlockState().setValue(PART, e.getValue()), 3);
		}
	}

	@Override
	public boolean hasAnalogOutputSignal(BlockState state) {
		return state.getValue(PART) == Part.CORE;
	}

	@Override
	public int getAnalogOutputSignal(BlockState blockState, Level world, BlockPos pos) {
		BlockEntity tileentity = world.getBlockEntity(pos);
		if (tileentity instanceof ObsidianBeaconBlockEntity be)
			return AbstractContainerMenu.getRedstoneSignalFromContainer(be);
		else
			return 0;
	}
}
