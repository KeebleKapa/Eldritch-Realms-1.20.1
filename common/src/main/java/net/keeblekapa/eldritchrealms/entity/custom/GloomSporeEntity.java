package net.keeblekapa.eldritchrealms.entity.custom;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class GloomSporeEntity extends Monster {

	// Behavior settings
	private static final double IDLE_SPEED = 0.06D;
	private static final double PURSUIT_SPEED = 0.12D;
	private static final double ATTACK_RADIUS = 1.75D;

	private static final int ATTACK_COOLDOWN = 100;
	private static final int POISON_DURATION = 80;

	private Vec3 wanderTarget;
	private Vec3 wanderCenter;

	private int wanderTimer = 0;
	private int attackCooldown = 0;

	public GloomSporeEntity(
			EntityType<? extends Monster> entityType,
			Level world) {

		super(entityType, world);

		this.setNoGravity(true);
		this.xpReward = 2;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, 6.0D)
				.add(Attributes.MOVEMENT_SPEED, 0.15D)
				.add(Attributes.FLYING_SPEED, 0.15D)
				.add(Attributes.ATTACK_DAMAGE, 1.0D)
				.add(Attributes.FOLLOW_RANGE, 16.0D);
	}

	@Override
	protected void registerGoals() {
		super.registerGoals();

		// Detect nearby survival and adventure mode players
		this.targetSelector.addGoal(
				1,
				new NearestAttackableTargetGoal<>(this, Player.class, true)
		);
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();

		this.setNoGravity(true);

		if (attackCooldown > 0) {
			attackCooldown--;
		}

		LivingEntity target = this.getTarget();

		if (target != null
				&& target.isAlive()
				&& this.hasLineOfSight(target)) {

			pursueTarget(target);

		} else {
			wander();
		}

		spawnAmbientParticles();
	}

	// Player pursuit
	private void pursueTarget(LivingEntity target) {

		Vec3 targetPosition = new Vec3(
				target.getX(),
				target.getY(0.5D),
				target.getZ()
		);

		Vec3 difference = targetPosition.subtract(this.position());

		double distance = difference.length();

		if (distance > ATTACK_RADIUS * 0.8D) {

			moveTowards(targetPosition, PURSUIT_SPEED);

		} else {

			// Hover near the player instead of colliding
			this.setDeltaMovement(this.getDeltaMovement().scale(0.75D));
		}

		if (distance <= ATTACK_RADIUS && attackCooldown <= 0) {

			releaseSpores();
			attackCooldown = ATTACK_COOLDOWN;
		}

		// Reset wandering destination after pursuing a player
		wanderTarget = null;
		wanderCenter = null;
	}

	// Random floating movement
	private void wander() {

		if (wanderCenter == null) {
			wanderCenter = this.position().add(0.0D, 0.8D, 0.0D);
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

	// Smooth flight movement
	private void moveTowards(Vec3 destination, double speed) {

		Vec3 difference = destination.subtract(this.position());

		if (difference.lengthSqr() < 0.01D) {
			this.setDeltaMovement(this.getDeltaMovement().scale(0.8D));
			return;
		}

		Vec3 desiredVelocity = difference.normalize().scale(speed);

		// Gradually accelerate and change direction
		Vec3 newVelocity = this.getDeltaMovement()
				.scale(0.8D)
				.add(desiredVelocity.scale(0.2D));

		// Prevent movement through solid obstacles
		if (this.level().noCollision(
				this,
				this.getBoundingBox().move(newVelocity))) {

			this.setDeltaMovement(newVelocity);

		} else {

			this.setDeltaMovement(this.getDeltaMovement().scale(0.1D));

			wanderTarget = null;
			wanderTimer = 0;
		}
	}

	// Area-of-effect poison attack
	private void releaseSpores() {

		if (!(this.level() instanceof ServerLevel world)) {
			return;
		}

		world.sendParticles(
				ParticleTypes.SPORE_BLOSSOM_AIR,
				this.getX(),
				this.getY(0.5D),
				this.getZ(),
				40,
				0.65D,
				0.65D,
				0.65D,
				0.02D
		);

		for (Player player : world.getEntitiesOfClass(
				Player.class,
				this.getBoundingBox().inflate(ATTACK_RADIUS),
				player -> player.isAlive()
						&& !player.isCreative()
						&& !player.isSpectator())) {

			Vec3 playerCenter = new Vec3(
					player.getX(),
					player.getY(0.5D),
					player.getZ()
			);

			if (this.position().distanceToSqr(playerCenter)
					<= ATTACK_RADIUS * ATTACK_RADIUS
					&& this.hasLineOfSight(player)) {

				// Small amount of direct damage
				player.hurt(
						this.damageSources().mobAttack(this),
						1.0F
				);

				// Apply Poison I
				player.addEffect(
						new MobEffectInstance(
								MobEffects.POISON,
								POISON_DURATION,
								0
						),
						this
				);
			}
		}
	}

	// Ambient spores while floating
	private void spawnAmbientParticles() {

		if (this.tickCount % 8 == 0
				&& this.level() instanceof ServerLevel world) {

			world.sendParticles(
					ParticleTypes.SPORE_BLOSSOM_AIR,
					this.getX(),
					this.getY(0.5D),
					this.getZ(),
					1,
					0.12D,
					0.12D,
					0.12D,
					0.005D
			);
		}
	}

	// Prevent poison from affecting the Gloom Spore
	@Override
	public boolean canBeAffected(MobEffectInstance effect) {

		if (effect.getEffect() == MobEffects.POISON) {
			return false;
		}

		return super.canBeAffected(effect);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return null;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.SLIME_HURT_SMALL;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.SLIME_DEATH_SMALL;
	}

	@Override
	protected float getSoundVolume() {
		return 0.3F;
	}
}