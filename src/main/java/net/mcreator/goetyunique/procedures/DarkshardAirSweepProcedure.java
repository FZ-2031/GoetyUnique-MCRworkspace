package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.GoetyUniqueMod;

import javax.annotation.Nullable;

import java.util.function.Supplier;
import java.util.Comparator;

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
		boolean found = false;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.DARKSHARD.get()
				|| (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.BROADSWORD.get()) {
			if (entity instanceof net.minecraft.world.entity.player.Player && !entity.level().isClientSide() && ((net.minecraft.world.entity.player.Player) entity).getAttackStrengthScale(0.5F) > 0.9F && entity.onGround()) {
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class,
							new AABB(_center, _center).inflate(
									(2 * (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get()) ? _livingEntity5.getAttribute(ForgeMod.ENTITY_REACH.get()).getValue() : 0)) / 2d),
							e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (entityiterator != entity && entityiterator instanceof LivingEntity _tgt && entity instanceof LivingEntity _src && !(_tgt instanceof net.minecraft.world.entity.decoration.ArmorStand _as && _as.isMarker())
								&& !_src.isAlliedTo(_tgt) && !_tgt.isAlliedTo(_src) && _src.getLookAngle().normalize().dot(new Vec3(_tgt.getX() - _src.getX(), _tgt.getY(0.5) - _src.getY(0.5), _tgt.getZ() - _src.getZ()).normalize()) > 0.5) {
							if (Math.sqrt(Math.pow(entity.getY() - entityiterator.getY(), 2) + Math.pow(entity.getX() - entityiterator.getX(), 2) + Math.pow(entity.getZ() - entityiterator.getZ(), 2)) <= (entity instanceof LivingEntity _livingEntity12
									&& _livingEntity12.getAttributes().hasAttribute(ForgeMod.ENTITY_REACH.get()) ? _livingEntity12.getAttribute(ForgeMod.ENTITY_REACH.get()).getValue() : 0)) {
								found = true;
								entityiterator.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.PLAYER_ATTACK), entity),
										(float) ((1 + 0.25 * (entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(Enchantments.SWEEPING_EDGE))
												* (entity instanceof LivingEntity _livingEntity15 && _livingEntity15.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity15.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0)));
							}
						}
					}
				}
				if (found) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.claymore")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:block.dark_altar.pick.claymore")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
					if (world instanceof ServerLevel _level)
						_level.sendParticles(ParticleTypes.SWEEP_ATTACK, (x + entity.getLookAngle().x), (y + entity.getLookAngle().y + 0.75 * entity.getBbHeight()), (z + entity.getLookAngle().z), 1, 0, 0, 0, 0);
				}
			} else {
				return;
			}
		} else {
			return;
		}
	}
}