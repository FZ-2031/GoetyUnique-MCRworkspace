package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionHand;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;

import javax.annotation.Nullable;

import java.util.concurrent.atomic.AtomicReference;

@Mod.EventBusSubscriber
public class GUItemsCraftSoundProcedure {
	@SubscribeEvent
	public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
		if (event.getHand() != InteractionHand.MAIN_HAND)
			return;
		execute(event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getLevel().getBlockState(event.getPos()));
	}

	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		execute(null, world, x, y, z, blockstate);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		ItemStack item = ItemStack.EMPTY;
		if ((ForgeRegistries.BLOCKS.getKey(blockstate.getBlock()).toString()).contains("goety:dark_altar")) {
			item = (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).copy();
			if (item.getItem() == ItemStack.EMPTY.getItem()) {
				return;
			} else {
				if (item.getItem() == GoetyUniqueModItems.POWER_BOW.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.power_bow")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.power_bow")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.ELITE_POWER_BOW.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.elite_power_bow")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.elite_power_bow")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.SOUL_CROSSBOW.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.soul_crossbow")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.soul_crossbow")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.CORRUPTED_CROSSBOW.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.corrupted_crossbow")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.corrupted_crossbow")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.LIGHTNING_QUIVER.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.lightning_quiver")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.lightning_quiver")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.VOID_QUIVER.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.void_quiver")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.void_quiver")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.CACAPHONOUS_CLEAVER.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.soul_heal")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.soul_heal")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
				if (item.getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y + 1, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.call_of_the_void")), SoundSource.BLOCKS, 2, 1);
						} else {
							_level.playLocalSound(x, (y + 1), z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.call_of_the_void")), SoundSource.BLOCKS, 2, 1, false);
						}
					}
					return;
				}
			}
		}
	}

	private static ItemStack itemFromBlockInventory(LevelAccessor level, BlockPos pos, int slot) {
		AtomicReference<ItemStack> result = new AtomicReference<>(ItemStack.EMPTY);
		BlockEntity entity = level.getBlockEntity(pos);
		if (entity != null)
			entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> result.set(capability.getStackInSlot(slot)));
		return result.get();
	}
}