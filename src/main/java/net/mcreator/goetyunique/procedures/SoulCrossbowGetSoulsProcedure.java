package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.common.capabilities.ForgeCapabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.GetSouls;

import java.util.concurrent.atomic.AtomicReference;

public class SoulCrossbowGetSoulsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double soul = 0;
		double cost = 0;
		double souleater = 0;
		double maxsouleater = 0;
		if (entity instanceof Player) {
			if (ModList.get().isLoaded("goety")) {
				maxsouleater = 0;
				{
					AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
					entity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(_iitemhandlerref::set);
					if (_iitemhandlerref.get() != null) {
						for (int _idx = 0; _idx < _iitemhandlerref.get().getSlots(); _idx++) {
							ItemStack itemstackiterator = _iitemhandlerref.get().getStackInSlot(_idx).copy();
							souleater = GetSoulEaterProcedure.execute(itemstackiterator);
							if (souleater > maxsouleater) {
								maxsouleater = souleater;
							}
						}
					}
				}
				cost = (1 + 2 * itemstack.getEnchantmentLevel(Enchantments.MULTISHOT)) * 10 * (maxsouleater + 1);
				if (!GetSouls.tryConsumeSoulEnergy((Player) entity, cost)) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.fire.extinguish")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("block.fire.extinguish")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					itemstack.getOrCreateTag().putBoolean("Charged", false);
				}
			}
		}
	}
}