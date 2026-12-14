package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

public class GiantFireworkHitEntityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity, Entity sourceentity) {
		if (immediatesourceentity == null || sourceentity == null)
			return;
		Entity a = null;
		Entity b = null;
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.generic.explode")), SoundSource.NEUTRAL, 4, 1);
			} else {
				_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.generic.explode")), SoundSource.NEUTRAL, 4, 1, false);
			}
		}
		if (world instanceof ServerLevel _level)
			_level.sendParticles(ParticleTypes.EXPLOSION, x, y, z, 10, 0.5, 0.1, 0.5, 0.1);
		a = sourceentity;
		b = immediatesourceentity;
		{
			net.minecraft.world.level.Level lvl = immediatesourceentity.level();
			if (!lvl.isClientSide()) {
				net.minecraft.world.entity.Entity owner = (sourceentity != null) ? sourceentity : immediatesourceentity;
				// ---- 1) 烟火之星：8 条 → 单颗伤害 5 + 2×8 = 21 ----
				net.minecraft.nbt.ListTag list = new net.minecraft.nbt.ListTag();
				for (int k = 0; k < 8; k++) {
					net.minecraft.nbt.CompoundTag star = new net.minecraft.nbt.CompoundTag();
					star.putByte("Type", (byte) net.minecraft.world.item.FireworkRocketItem.Shape.BURST.getId());
					star.putIntArray("Colors", new int[]{net.minecraft.world.item.DyeColor.values()[lvl.random.nextInt(16)].getFireworkColor()});
					if (lvl.random.nextBoolean())
						star.putBoolean("Trail", true);
					if (lvl.random.nextBoolean())
						star.putBoolean("Flicker", true);
					list.add(star);
				}
				net.minecraft.world.item.ItemStack stack = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.FIREWORK_ROCKET);
				stack.getOrCreateTagElement("Fireworks").put("Explosions", list);
				stack.getOrCreateTagElement("Fireworks").putByte("Flight", (byte) 1);
				// ---- 2) 齐射 8~23 颗，逐颗打上防连锁标记 ----
				int n = 10;
				for (int i = 0; i < n; i++) {
					net.minecraft.world.entity.projectile.FireworkRocketEntity rocket = new net.minecraft.world.entity.projectile.FireworkRocketEntity(lvl, stack.copy(), owner, immediatesourceentity.getX(), immediatesourceentity.getY(),
							immediatesourceentity.getZ(), true);
					rocket.shootFromRotation(immediatesourceentity, lvl.random.nextFloat() * 360.0F, lvl.random.nextFloat() * 90.0F - 75.0F, 0.0F, 3.0F, 0.1F);
					rocket.getPersistentData().putBoolean("goetyunique_barrage", true); // ← 防连锁标记
					lvl.addFreshEntity(rocket);
				}
			}
		}
	}
}