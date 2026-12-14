package net.mcreator.goetyunique.blockentity;

import com.Polarice3.Goety.api.blocks.entities.IOwnedBlock;
import com.Polarice3.Goety.api.blocks.entities.ITrainingBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

import net.mcreator.goetyunique.block.entity.ObsidianBeaconBlockEntity;

import javax.annotation.Nullable;
import java.util.UUID;

public class GoetyObsidianBeaconBlockEntity extends ObsidianBeaconBlockEntity implements IOwnedBlock, ITrainingBlock {

	public GoetyObsidianBeaconBlockEntity(BlockPos pos, BlockState state) {
		super(pos, state);
	}

	// ===== IOwnedBlock =====
	@Override
	public Player getPlayer() {
		UUID owner = getOwnerUUID();
		return owner != null && this.getLevel() != null ? this.getLevel().getPlayerByUUID(owner) : null;
	}

	@Override
	@Nullable
	public UUID getOwnerUUID() {
		return this.getPersistentData().hasUUID("Owner")
			? this.getPersistentData().getUUID("Owner") : null;
	}

	@Override
	public void setOwnerUUID(@Nullable UUID uuid) {
		if (uuid != null)
			this.getPersistentData().putUUID("Owner", uuid);
		else
			this.getPersistentData().remove("Owner");
		this.setChanged();
	}

	@Override
	public LivingEntity getTrueOwner() {
		return this.getPlayer();
	}

	// ===== ITrainingBlock =====
	@Override
	public int getTrainingTime() {
		return (int) this.getPersistentData().getDouble("Progress");
	}

	@Override
	public int getMaxTrainTime() {
		return Math.max(1, (int) this.getPersistentData().getDouble("Max"));
	}

	@Override
	public int amountTrainLeft() {
		return (int) this.getPersistentData().getDouble("Count");
	}

	@Override
	public int maxTrainAmount() {
		return 4;
	}

	@Override
	public EntityType<?> getTrainMob() {
		return EntityType.byString(this.getPersistentData().getString("MobType")).orElse(EntityType.PIG);
	}

	@Override
	public boolean reachedLimit() {
		return false;
	}
}
