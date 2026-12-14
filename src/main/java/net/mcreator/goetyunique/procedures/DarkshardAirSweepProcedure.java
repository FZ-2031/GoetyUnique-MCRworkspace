package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.GoetyUniqueMod;

import javax.annotation.Nullable;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(value = {Dist.CLIENT})
public class DarkshardAirSweepProcedure {
	@SubscribeEvent
	public static void onLeftClick(PlayerInteractEvent.LeftClickEmpty event) {
		GoetyUniqueMod.PACKET_HANDLER.sendToServer(new DarkshardAirSweepMessage());
		execute(event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), event.getEntity());
	}

	@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
	public static class DarkshardAirSweepMessage {
		public DarkshardAirSweepMessage() {
		}

		public DarkshardAirSweepMessage(FriendlyByteBuf buffer) {
		}

		public static void buffer(DarkshardAirSweepMessage message, FriendlyByteBuf buffer) {
		}

		public static void handler(DarkshardAirSweepMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
			NetworkEvent.Context context = contextSupplier.get();
			context.enqueueWork(() -> {
				if (!context.getSender().level().hasChunkAt(context.getSender().blockPosition()))
					return;
				execute(context.getSender().level(), context.getSender().getX(), context.getSender().getY(), context.getSender().getZ(), context.getSender());
			});
			context.setPacketHandled(true);
		}

		@SubscribeEvent
		public static void registerMessage(FMLCommonSetupEvent event) {
			GoetyUniqueMod.addNetworkMessage(DarkshardAirSweepMessage.class, DarkshardAirSweepMessage::buffer, DarkshardAirSweepMessage::new, DarkshardAirSweepMessage::handler);
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		Entity e = null;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.DARKSHARD.get()) {
			e = entity;
			if (e instanceof net.minecraft.world.entity.player.Player && !e.level().isClientSide() && ((net.minecraft.world.entity.player.Player) e).getAttackStrengthScale(0.5F) > 0.9F && entity.onGround()) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.attack.sweep")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.player.attack.sweep")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
				net.minecraft.world.entity.player.Player player = (net.minecraft.world.entity.player.Player) e;
				net.minecraft.world.item.ItemStack stack = player.getMainHandItem();
				net.minecraft.world.entity.LivingEntity exempt = null;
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
}