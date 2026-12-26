package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModParticleTypes;

import java.util.concurrent.atomic.AtomicReference;

public class ObsidianBeaconTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		Entity spawn = null;
		String register = "";
		double sx = 0;
		double sy = 0;
		double sz = 0;
		if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Ticks") > 0) {
			if (!world.isClientSide()) {
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockEntity _blockEntity = world.getBlockEntity(_bp);
				BlockState _bs = world.getBlockState(_bp);
				if (_blockEntity != null)
					_blockEntity.getPersistentData().putDouble("Ticks", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Ticks") - 1));
				if (world instanceof Level _level)
					_level.sendBlockUpdated(_bp, _bs, _bs, 3);
			}
		}
		if (getBlockNBTLogic(world, BlockPos.containing(x, y, z), "Cooling")) {
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Cooldown") > 0) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putDouble("Cooldown", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Cooldown") - 1));
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			} else {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putBoolean("Cooling", false);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.beacon.open")), SoundSource.BLOCKS, 6, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.beacon.open")), SoundSource.BLOCKS, 6, 1, false);
					}
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putDouble("Ticks", 80);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		} else {
			if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Count") >= 4) {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putDouble("Count", 0);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putBoolean("Cooling", true);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putDouble("Cooldown", 3600);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putDouble("Ticks", 60);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.beacon.deactivate")), SoundSource.BLOCKS, 6, (float) 0.5);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.beacon.deactivate")), SoundSource.BLOCKS, 6, (float) 0.5, false);
					}
				}
			}
			if ((itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == Blocks.CRYING_OBSIDIAN.asItem()) {
				if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Progress") == 0) {
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.OBSIDIAN_BEAM.get()), (x + 0.5), (y + 4), (z + 0.5), 1, 0, 0, 0, 0);
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.beacon.ambient")), SoundSource.BLOCKS, 6, (float) 0.5);
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.beacon.ambient")), SoundSource.BLOCKS, 6, (float) 0.5, false);
						}
					}
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null)
							_blockEntity.getPersistentData().putDouble("Progress", 1);
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
				} else {
					if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Progress") > 0) {
						if (!world.isClientSide()) {
							BlockPos _bp = BlockPos.containing(x, y, z);
							BlockEntity _blockEntity = world.getBlockEntity(_bp);
							BlockState _bs = world.getBlockState(_bp);
							if (_blockEntity != null)
								_blockEntity.getPersistentData().putDouble("Progress", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Progress") + 1));
							if (world instanceof Level _level)
								_level.sendBlockUpdated(_bp, _bs, _bs, 3);
						}
					} else {
						if (!world.isClientSide()) {
							BlockPos _bp = BlockPos.containing(x, y, z);
							BlockEntity _blockEntity = world.getBlockEntity(_bp);
							BlockState _bs = world.getBlockState(_bp);
							if (_blockEntity != null)
								_blockEntity.getPersistentData().putDouble("Progress", 0);
							if (world instanceof Level _level)
								_level.sendBlockUpdated(_bp, _bs, _bs, 3);
						}
					}
				}
				if (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Progress") >= getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Max")) {
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null)
							_blockEntity.getPersistentData().putDouble("Progress", 0);
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.OBSIDIAN_BEAM.get()), (x + 0.5), (y + 4), (z + 0.5), 1, 0, 0, 0, 0);
					if (!world.isClientSide()) {
						BlockPos _bp = BlockPos.containing(x, y, z);
						BlockEntity _blockEntity = world.getBlockEntity(_bp);
						BlockState _bs = world.getBlockState(_bp);
						if (_blockEntity != null)
							_blockEntity.getPersistentData().putDouble("Count", (getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Count") + 1));
						if (world instanceof Level _level)
							_level.sendBlockUpdated(_bp, _bs, _bs, 3);
					}
					register = getBlockNBTString(world, BlockPos.containing(x, y, z), "MobType");
					if (Math.random() < 0.5) {
						sx = x + 0.5 + Mth.nextInt(RandomSource.create(), 2, 5);
					} else {
						sx = x + 0.5 + Mth.nextInt(RandomSource.create(), -5, -2);
					}
					if (Math.random() < 0.5) {
						sz = z + 0.5 + Mth.nextInt(RandomSource.create(), 2, 5);
					} else {
						sz = z + 0.5 + Mth.nextInt(RandomSource.create(), -5, -2);
					}
					sy = y;
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.OBSIDIAN_BEAM.get()), sx, (sy + 4), sz, 1, 0, 0, 0, 0);
					{
						BlockEntity _ent = world.getBlockEntity(BlockPos.containing(x, y, z));
						if (_ent != null) {
							final int _slotid = 0;
							final int _amount = 1;
							_ent.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
								if (capability instanceof IItemHandlerModifiable) {
									ItemStack _stk = capability.getStackInSlot(_slotid).copy();
									_stk.shrink(_amount);
									((IItemHandlerModifiable) capability).setStackInSlot(_slotid, _stk);
								}
							});
						}
					}
					// ---------- 先读核心 Owner ----------
					java.util.UUID _ownerId = null;
					net.minecraft.world.level.block.entity.BlockEntity _be = world.getBlockEntity(net.minecraft.core.BlockPos.containing(x, y, z));
					if (_be != null && _be.getPersistentData().hasUUID("Owner")) {
						_ownerId = _be.getPersistentData().getUUID("Owner");
					}
					// ---------- 生成 ----------
					net.minecraft.world.entity.EntityType<?> _type = net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getValue(new net.minecraft.resources.ResourceLocation(register));
					if (world instanceof net.minecraft.server.level.ServerLevel _lvl && _type != null) {
						double[][] _offs = {{0, 0}, {3, 0}, {-3, 0}, {0, 3}, {0, -3}, {3, 3}, {-3, 3}, {3, -3}, {-3, -3}};
						for (double[] _o : _offs) {
							net.minecraft.world.entity.Entity _spawn = _type.create(_lvl);
							if (_spawn == null)
								break;
							_spawn.moveTo(sx + _o[0], sy, sz + _o[1], _lvl.getRandom().nextFloat() * 360.0F, 0.0F);
							// ---------- 认主第一步：NBT 往返法（通用，不依赖任何 mod 类） ----------
							// saveWithoutId 产出完整存档 NBT（含 Pos），load 回灌安全；
							// 必须放在 finalizeSpawn 之前，否则 Goety 野生判定会召唤异教徒
							if (_ownerId != null) {
								net.minecraft.nbt.CompoundTag _tag = _spawn.saveWithoutId(new net.minecraft.nbt.CompoundTag());
								_tag.putUUID("Owner", _ownerId);
								_tag.putBoolean("Tamed", true); // 原版狼/猫用
								_tag.putBoolean("Tame", true); // 马类用
								_spawn.load(_tag);
							}
							// ---------- 认主第二步：Goety 数据通道（锁链渲染的关键） ----------
							// 反射调用 IOwned.setTrueOwner(LivingEntity)：写入 OwnerId + OwnerClientId，
							// 两个字段都是 SynchedEntityData，服务端写入后自动同步到客户端。
							// 之前缺这一步时，clientId 只能在主人进服 20 刻内由 ownerCheck() 回填，
							// 中途召唤的柱子永远是 -1，ObsidianMonolithRenderer 就永远不画锁链。
							if (_ownerId != null) {
								net.minecraft.world.entity.Entity _ownerEnt = _lvl.getPlayerByUUID(_ownerId);
								if (_ownerEnt == null)
									_ownerEnt = _lvl.getEntity(_ownerId);
								if (_ownerEnt instanceof net.minecraft.world.entity.LivingEntity _ownerLiv) {
									try {
										Class<?> _io = Class.forName("com.Polarice3.Goety.api.entities.IOwned");
										if (_io.isInstance(_spawn)) {
											_io.getMethod("setTrueOwner", net.minecraft.world.entity.LivingEntity.class).invoke(_spawn, _ownerLiv);
										}
									} catch (Throwable _ignored) {
									}
								}
							}
							if (_spawn instanceof net.minecraft.world.entity.Mob _mob)
								_mob.finalizeSpawn(_lvl, _lvl.getCurrentDifficultyAt(_spawn.blockPosition()), net.minecraft.world.entity.MobSpawnType.COMMAND, null, null);
							if (!_spawn.isRemoved() && _lvl.addFreshEntity(_spawn)) {
								spawn = _spawn;
								break;
							}
						}
					}
					if (spawn instanceof net.minecraft.world.entity.Mob _m) {
						_m.setTarget(null);
					}
				}
			} else {
				if (!world.isClientSide()) {
					BlockPos _bp = BlockPos.containing(x, y, z);
					BlockEntity _blockEntity = world.getBlockEntity(_bp);
					BlockState _bs = world.getBlockState(_bp);
					if (_blockEntity != null)
						_blockEntity.getPersistentData().putDouble("Progress", 0);
					if (world instanceof Level _level)
						_level.sendBlockUpdated(_bp, _bs, _bs, 3);
				}
			}
		}
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDouble(tag);
		return -1;
	}

	private static boolean getBlockNBTLogic(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getBoolean(tag);
		return false;
	}

	private static ItemStack itemFromBlockInventory(LevelAccessor level, BlockPos pos, int slot) {
		AtomicReference<ItemStack> result = new AtomicReference<>(ItemStack.EMPTY);
		BlockEntity entity = level.getBlockEntity(pos);
		if (entity != null)
			entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> result.set(capability.getStackInSlot(slot)));
		return result.get();
	}

	private static String getBlockNBTString(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getString(tag);
		return "";
	}
}