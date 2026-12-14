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
			net.minecraft.nbt.CompoundTag tag = tamed.saveWithoutId(new net.minecraft.nbt.CompoundTag());
			tag.putUUID("Owner", tamer.getUUID()); // UUID 转成 [I; a,b,c,d] 写入 Owner
			tag.putBoolean("Tamed", true); // 原版 TamableAnimal（狼/猫）
			tag.putBoolean("Tame", true); // 马/驴/骆驼等 AbstractHorse
			tamed.load(tag); // 重新读回，Owner/Tame 即刻生效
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