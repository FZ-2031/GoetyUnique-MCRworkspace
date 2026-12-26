package net.mcreator.goetyunique.procedures;

import net.minecraftforge.common.ForgeMod;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;

public class HypnotismTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		if (entity instanceof Player) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 20, 1, false, false));
			sx = (-5) - (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0);
			found = false;
			for (int index0 = 0; index0 < 2 * (5 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0)); index0++) {
				sy = (-5) - (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0);
				for (int index1 = 0; index1 < 2
						* (5 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0)); index1++) {
					sz = (-5) - (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0);
					for (int index2 = 0; index2 < 2
							* (5 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0)); index2++) {
						if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).is(BlockTags.create(ResourceLocation.parse("goety_unique:hypnotism_effect_blocks")))) {
							entity.push((sx * 0.005), 0, (sz * 0.005));
							if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getDuration() : 0) <= 20
									* (1 + (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getAmplifier() : 0))) {
								if (entity instanceof net.minecraft.server.level.ServerPlayer _sp) {
									double _tx = x + sx;
									double _ty = y + sy;
									double _tz = z + sz;
									_sp.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES, new net.minecraft.world.phys.Vec3(_tx, _ty, _tz));
								}
							}
							if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.HYPNOTISM.get()).getDuration() : 0) <= 1) {
								if (Math.pow(sx, 2) + Math.pow(sy, 2) + Math.pow(sz, 2) <= Math
										.pow(entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(ForgeMod.BLOCK_REACH.get()) ? _livingEntity14.getAttribute(ForgeMod.BLOCK_REACH.get()).getValue() : 0, 2)) {
									if (entity instanceof Player _player) {
										BlockPos _bp = BlockPos.containing(x + sx, y + sy, z + sz);
										_player.level().getBlockState(_bp).use(_player.level(), _player, InteractionHand.MAIN_HAND, BlockHitResult.miss(new Vec3(_bp.getX(), _bp.getY(), _bp.getZ()), Direction.UP, _bp));
									}
								}
							}
							found = true;
							break;
						}
						sz = sz + 1;
					}
					if (found == true) {
						break;
					}
					sy = sy + 1;
				}
				if (found == true) {
					break;
				}
				sx = sx + 1;
			}
		} else {
			return;
		}
	}
}