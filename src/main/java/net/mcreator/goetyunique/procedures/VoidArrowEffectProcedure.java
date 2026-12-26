package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

public class VoidArrowEffectProcedure {
	public static void execute(Entity entity, Entity immediatesourceentity, Entity sourceentity) {
		if (entity == null || immediatesourceentity == null || sourceentity == null)
			return;
		if (sourceentity != null) {
			{
				Entity _ent = sourceentity;
				if (!_ent.level().isClientSide() && _ent.getServer() != null) {
					_ent.getServer().getCommands().performPrefixedCommand(
							new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4, _ent.getName().getString(), _ent.getDisplayName(),
									_ent.level().getServer(), _ent),
							("effect give " + (entity.getStringUUID() + "" + (" goety:void_touched " + (new java.text.DecimalFormat("##.##").format(5 + 2 * immediatesourceentity.getPersistentData().getDouble("duration")) + ""
									+ (" " + new java.text.DecimalFormat("##.##").format(immediatesourceentity.getPersistentData().getDouble("amplifier"))))))));
				}
			}
		}
	}
}