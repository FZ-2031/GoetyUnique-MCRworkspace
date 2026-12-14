package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

public class DarkshardGiveEffectProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity, ItemStack itemstack) {
		if (entity == null || sourceentity == null)
			return;
		Entity e = null;
		e = sourceentity;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(GoetyUniqueModMobEffects.ECHO_STROKE.get(), 150 + 30 * itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()),
					1 + itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()), true, false));
		if (sourceentity.onGround() && e instanceof net.minecraft.world.entity.player.Player && !e.level().isClientSide() && ((net.minecraft.world.entity.player.Player) e).getAttackStrengthScale(0.5F) > 0.9F) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.attack.sweep")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.attack.sweep")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			if (!(e instanceof net.minecraft.world.entity.player.Player))
				return;
			net.minecraft.world.entity.player.Player player = (net.minecraft.world.entity.player.Player) e;
			net.minecraft.world.item.ItemStack stack = player.getMainHandItem();
			net.minecraft.world.entity.LivingEntity exempt = entity instanceof net.minecraft.world.entity.LivingEntity ? (net.minecraft.world.entity.LivingEntity) entity : null;
			float baseDamage = (float) player.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE);
			int sweepingLevel = net.minecraft.world.item.enchantment.EnchantmentHelper.getEnchantmentLevel(net.minecraft.world.item.enchantment.Enchantments.SWEEPING_EDGE, player);
			double range = 2.0D;
			double entityReach = player.getAttributeValue(net.minecraftforge.common.ForgeMod.ENTITY_REACH.get());
			net.minecraft.world.phys.AABB sweepBox = player.getBoundingBox().inflate(range, 0.25D, range);
			boolean hitAny = false;
			for (net.minecraft.world.entity.LivingEntity target : player.level().getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, sweepBox)) {
				if (target == player || target == exempt)
					continue;
				if (target instanceof net.minecraft.world.entity.decoration.ArmorStand && ((net.minecraft.world.entity.decoration.ArmorStand) target).isMarker())
					continue;
				if (!player.canAttack(target) || player.isAlliedTo(target) || target.isAlliedTo(player))
					continue;
				if (player.distanceToSqr(target) > net.minecraft.util.Mth.square(range + entityReach))
					continue;
				float bonus = net.minecraft.world.item.enchantment.EnchantmentHelper.getDamageBonus(stack, target.getMobType());
				int capped = Math.min(sweepingLevel, 10);
				float damage = (baseDamage + bonus) * (1.0F + capped * 0.1F);
				float yaw = player.getYRot() * ((float) Math.PI / 180F);
				target.knockback(0.4F, net.minecraft.util.Mth.sin(yaw), -net.minecraft.util.Mth.cos(yaw));
				target.hurt(player.damageSources().playerAttack(player), damage);
				hitAny = true;
			}
			if (hitAny) {
				player.sweepAttack();
			}
			float yawRad = player.getYRot() * ((float) Math.PI / 180F);
			for (int i = -2; i <= 2; i++) {
				float a = yawRad + i * 0.28F;
				double px = player.getX() - net.minecraft.util.Mth.sin(a) * 2.2D;
				double pz = player.getZ() + net.minecraft.util.Mth.cos(a) * 2.2D;
				double vx = -net.minecraft.util.Mth.sin(a) * 0.25D;
				double vz = net.minecraft.util.Mth.cos(a) * 0.25D;
				((net.minecraft.server.level.ServerLevel) player.level()).sendParticles(net.minecraft.core.particles.ParticleTypes.SWEEP_ATTACK, px, player.getY(0.5D), pz, 0, vx, 0.0D, vz, 0.0D);
			}
		}
	}
}