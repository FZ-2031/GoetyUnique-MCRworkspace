package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.common.ForgeMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

import java.util.Comparator;

public class DarkshardGiveEffectProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity, ItemStack itemstack) {
		if (entity == null || sourceentity == null)
			return;
		if (itemstack.getItem() == GoetyUniqueModItems.DARKSHARD.get()) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(GoetyUniqueModMobEffects.ECHO_STROKE.get(), 150 + 30 * itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()),
						1 + itemstack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()), false, false));
		}
		if (sourceentity.onGround() && sourceentity instanceof net.minecraft.world.entity.player.Player && !sourceentity.level().isClientSide() && ((net.minecraft.world.entity.player.Player) sourceentity).getAttackStrengthScale(0.5F) > 0.9F) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.claymore")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.claymore")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			if (world instanceof ServerLevel _level)
				_level.sendParticles(ParticleTypes.SWEEP_ATTACK, (x + sourceentity.getLookAngle().x), (y + sourceentity.getLookAngle().y), (z + sourceentity.getLookAngle().z), 1, 0, 0, 0, 0);
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(
						(2 * (sourceentity instanceof LivingEntity _livingEntity13 && _livingEntity13.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get()) ? _livingEntity13.getAttribute(ForgeMod.ENTITY_REACH.get()).getValue() : 0)) / 2d),
						e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (!(entityiterator == entity) && entityiterator != sourceentity && entityiterator instanceof LivingEntity _tgt && sourceentity instanceof LivingEntity _src
							&& _src.getLookAngle().normalize().dot(new Vec3(_tgt.getX() - _src.getX(), _tgt.getY(0.5) - _src.getY(0.5), _tgt.getZ() - _src.getZ()).normalize()) > 0.5) {
						if (Math.sqrt(Math.pow(sourceentity.getX() - entityiterator.getX(), 2) + Math.pow(sourceentity.getY() - entityiterator.getY(), 2) + Math.pow(sourceentity.getZ() - entityiterator.getZ(),
								2)) <= (sourceentity instanceof LivingEntity _livingEntity21 && _livingEntity21.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get()) ? _livingEntity21.getAttribute(ForgeMod.ENTITY_REACH.get()).getValue() : 0)) {
							entityiterator.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_ATTACK), sourceentity),
									(float) ((sourceentity instanceof LivingEntity _livingEntity22 && _livingEntity22.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity22.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0)
											* (1 + 0.25 * itemstack.getEnchantmentLevel(Enchantments.SWEEPING_EDGE))));
						}
					}
				}
			}
		}
	}
}