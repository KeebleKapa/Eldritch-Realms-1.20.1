package net.keeblekapa.eldritchrealms.entity.custom;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class GlimmerSporeEntity extends PathfinderMob {

	private static final double FLEE_RADIUS = 7.5D;
	private static final double HEAL_RADIUS = 4.0D;

	private static final double IDLE_SPEED = 0.06D;
	private static final double FLEE_SPEED = 0.18D;

	private static final int REGEN_DURATION = 100;
	private static final int REGEN_AMPLIFIER = 1;

	private Vec3 wanderTarget;
	private Vec3 wanderCenter;

	private int wanderTimer = 0;

	public GlimmerSporeEntity(
			EntityType<? extends PathfinderMob> entityType,
			Level world) {

		super(entityType, world);

		this.setNoGravity(true);
		this.xpReward = 2;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return PathfinderMob.createMobAttributes()
				.add(Attributes.MAX_HEALTH, 6.0D)
				.add(Attributes.MOVEMENT_SPEED, 0.15D)
				.add(Attributes.FLYING_SPEED, 0.18D)
				.add(Attributes.FOLLOW_RANGE, 7.5D);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();

		this.setNoGravity(true);

		if (!(this.level() instanceof ServerLevel world)) {
			return;
		}

		List<Player> nearbyPlayers =
				world.getEntitiesOfClass(
						Player.class,
						this.getBoundingBox().inflate(FLEE_RADIUS),
						player -> player.isAlive()
								&& !player.isSpectator()
								&& !player.isCreative()
				);

		Player nearestPlayer = null;
		double nearestDistance = FLEE_RADIUS * FLEE_RADIUS;

		for (Player player : nearbyPlayers) {

			Vec3 playerCenter = new Vec3(
					player.getX(),
					player.getY(0.5D),
					player.getZ()
			);

			double distance = this.position()
					.distanceToSqr(playerCenter);

			if (distance <= HEAL_RADIUS * HEAL_RADIUS
					&& this.hasLineOfSight(player)) {

				applyRegeneration(player);
			}

			if (distance <= nearestDistance) {
				nearestDistance = distance;
				nearestPlayer = player;
			}
		}

		if (nearestPlayer != null) {
			fleeFromPlayer(nearestPlayer);
		} else {
			wander();
		}

		spawnAmbientParticles(world);
	}

	private void applyRegeneration(Player player) {

		MobEffectInstance currentEffect =
				player.getEffect(MobEffects.REGENERATION);

		if (currentEffect == null
				|| currentEffect.getAmplifier() < REGEN_AMPLIFIER
				|| (currentEffect.getAmplifier() == REGEN_AMPLIFIER
				&& currentEffect.getDuration() <= 20)) {

			player.addEffect(
					new MobEffectInstance(
							MobEffects.REGENERATION,
							REGEN_DURATION,
							REGEN_AMPLIFIER,
							false,
							true,
							true
					),
					this
			);
		}
	}

	private void fleeFromPlayer(Player player) {

		Vec3 direction = new Vec3(
				this.getX() - player.getX(),
				0.0D,
				this.getZ() - player.getZ()
		);

		if (direction.lengthSqr() < 0.001D) {
			direction = new Vec3(
					this.random.nextDouble() - 0.5D,
					0.0D,
					this.random.nextDouble() - 0.5D
			);
		}

		direction = direction.normalize();

		Vec3 escapeTarget = this.position()
				.add(direction.scale(8.0D));

		moveTowards(escapeTarget, FLEE_SPEED);

		wanderTarget = null;
		wanderCenter = null;
		wanderTimer = 0;
	}

	private void wander() {

		if (wanderCenter == null) {
			wanderCenter = this.position();
		}

		if (wanderTarget == null
				|| wanderTimer <= 0
				|| this.position().distanceToSqr(wanderTarget) < 0.16D) {

			double x = (this.random.nextDouble() - 0.5D) * 8.0D;
			double y = (this.random.nextDouble() - 0.5D) * 2.0D;
			double z = (this.random.nextDouble() - 0.5D) * 8.0D;

			wanderTarget = wanderCenter.add(x, y, z);

			wanderTimer = 60 + this.random.nextInt(100);
		}

		wanderTimer--;

		moveTowards(wanderTarget, IDLE_SPEED);
	}

	private void moveTowards(Vec3 destination, double speed) {

		Vec3 difference = destination.subtract(this.position());

		if (difference.lengthSqr() < 0.01D) {
			this.setDeltaMovement(this.getDeltaMovement().scale(0.8D));
			return;
		}

		Vec3 desiredVelocity =
				difference.normalize().scale(speed);

		Vec3 newVelocity = this.getDeltaMovement()
				.scale(0.65D)
				.add(desiredVelocity.scale(0.35D));

		if (canMove(newVelocity)) {
			this.setDeltaMovement(newVelocity);
			return;
		}

		float[] alternativeAngles = {
				45.0F,
				-45.0F,
				90.0F,
				-90.0F
		};

		for (float angle : alternativeAngles) {

			Vec3 alternative = desiredVelocity.yRot(
					(float) Math.toRadians(angle)
			);

			if (canMove(alternative)) {
				this.setDeltaMovement(alternative);
				return;
			}
		}

		this.setDeltaMovement(Vec3.ZERO);

		wanderTarget = null;
		wanderTimer = 0;
	}

	private boolean canMove(Vec3 velocity) {
		return this.level().noCollision(
				this,
				this.getBoundingBox().move(velocity)
		);
	}

	private void spawnAmbientParticles(ServerLevel world) {

		if (this.tickCount % 8 == 0) {

			world.sendParticles(
					ParticleTypes.GLOW,
					this.getX(),
					this.getY(0.5D),
					this.getZ(),
					2,
					0.15D,
					0.15D,
					0.15D,
					0.005D
			);
		}
	}
}