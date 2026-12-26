package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.CommandSourceStack;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.context.CommandContext;

public class TameCommandProcedure {
	public static void execute(CommandContext<CommandSourceStack> arguments) {
		Entity tamed = null;
		Entity tamer = null;
		tamed = commandParameterEntity(arguments, "tamed");
		tamer = commandParameterEntity(arguments, "tamer");
		if (tamed != null && tamer != null && !tamed.level().isClientSide() && tamed != tamer) {
			// ① 原版 NBT 往返认主（TamableAnimal：狼/猫；AbstractHorse：马/驴/骆驼）
			net.minecraft.nbt.CompoundTag tag = tamed.saveWithoutId(new net.minecraft.nbt.CompoundTag());
			tag.putUUID("Owner", tamer.getUUID());
			tag.putBoolean("Tamed", true);
			tag.putBoolean("Tame", true);
			tamed.load(tag);
			// ② Goety 仆从类反射认主（IOwned.setTrueOwner：写 OwnerClientId，锁链渲染等客户端逻辑立即可用）
			if (tamer instanceof net.minecraft.world.entity.LivingEntity _ownerLiv) {
				try {
					Class<?> _io = Class.forName("com.Polarice3.Goety.api.entities.IOwned");
					if (_io.isInstance(tamed)) {
						_io.getMethod("setTrueOwner", net.minecraft.world.entity.LivingEntity.class).invoke(tamed, _ownerLiv);
					}
				} catch (Throwable _ignored) {
				}
			}
			final Entity tamedFinal = tamed;
			final Entity tamerFinal = tamer;
			arguments.getSource().sendSuccess(() -> net.minecraft.network.chat.Component.translatable("command.goety_unique.tame1").append(tamedFinal.getName()).append(net.minecraft.network.chat.Component.translatable("command.goety_unique.tame2"))
					.append(tamerFinal.getName()), false);
		} else {
			net.minecraft.network.chat.Component failMsg = net.minecraft.network.chat.Component.translatable("command.goety_unique.tame.fail1")
					.append(tamed != null ? tamed.getName() : net.minecraft.network.chat.Component.translatable("command.goety_unique.tame_no_entity")).append(net.minecraft.network.chat.Component.translatable("command.goety_unique.tame2"))
					.append(tamer != null ? tamer.getName() : net.minecraft.network.chat.Component.translatable("command.goety_unique.tame_no_entity")).withStyle(net.minecraft.ChatFormatting.RED);
			arguments.getSource().sendFailure(failMsg);
		}
	}

	private static Entity commandParameterEntity(CommandContext<CommandSourceStack> arguments, String parameter) {
		try {
			return EntityArgument.getEntity(arguments, parameter);
		} catch (CommandSyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}
}