package io.duskz.client.module.combat;

import java.util.Random;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.SilentRot;

/**
 * Glides the crosshair toward the target. Ported from Mochi AimAssistModule
 * ("Glides your crosshair toward your target") with the reference GUI's
 * settings layout (Aim Math, Horizontal/Vertical speed, Range, FOV, On Click,
 * Target Lock, Multipoint-style hitbox padding, Silent Rotations, Through Walls).
 */
public class AimAssistModule extends Module {
	private final ModeSetting aimMath = new ModeSetting("Aim Math", "Regular", "Regular", "Smooth");
	private final NumberSetting horizontalSpeed = new NumberSetting("Horizontal", 0.0, 100.0, 30.0, 1.0);
	private final NumberSetting verticalSpeed = new NumberSetting("Vertical", 0.0, 100.0, 30.0, 1.0);
	private final NumberSetting smoothing = new NumberSetting("Smoothing", 1.0, 10.0, 4.0, 0.5);
	private final NumberSetting randomness = new NumberSetting("Randomness", 0.0, 100.0, 10.0, 1.0);
	private final BooleanSetting silentAim = new BooleanSetting("Silent Rotations", false);
	private final BooleanSetting throughWalls = new BooleanSetting("Through Walls", false);
	private final BooleanSetting playersOnly = new BooleanSetting("Players Only", true);
	private final BooleanSetting onlyWeapon = new BooleanSetting("Only Weapon", true);
	private final BooleanSetting onClick = new BooleanSetting("On Click", false);
	private final BooleanSetting targetLock = new BooleanSetting("Target Lock", false);
	private final BooleanSetting prediction = new BooleanSetting("Prediction", true);
	private final NumberSetting predictionTimeMs = new NumberSetting("Prediction Time (ms)", 0.0, 500.0, 100.0, 10.0);
	private final NumberSetting range = new NumberSetting("Range", 1.0, 10.0, 6.0, 0.5);
	private final NumberSetting fov = new NumberSetting("FOV", 10.0, 180.0, 90.0, 1.0);
	private final NumberSetting hitboxPadding = new NumberSetting("Hitbox Padding", -0.5, 0.5, 0.0, 0.05);
	private final NumberSetting switchDelayMs = new NumberSetting("Switch Delay (ms)", 0.0, 1000.0, 0.0, 25.0);
	private final BooleanSetting verticalRotation = new BooleanSetting("Vertical Rotation", true);

	private static volatile Entity lastTarget;
	private static volatile Vec3d lastAimPoint;

	private final Random random = new Random();
	private Entity locked;
	private Entity current;
	private long lastSwitchMs;

	public AimAssistModule() {
		super("Aim Assist", "Glides your crosshair toward your target.", ModuleCategory.COMBAT);
		addSettings(this.aimMath, this.horizontalSpeed, this.verticalSpeed, this.smoothing, this.randomness,
			this.silentAim, this.throughWalls, this.playersOnly, this.onlyWeapon, this.onClick, this.targetLock,
			this.prediction, this.predictionTimeMs, this.verticalRotation, this.range, this.fov, this.hitboxPadding, this.switchDelayMs);
	}

	public static Entity getLastTarget() {
		return lastTarget;
	}

	public static Vec3d getLastAimPoint() {
		return lastAimPoint;
	}

	/** Records a landed attack target for Target HUD / Target ESP. */
	public static void touchLastTarget(Entity target) {
		lastTarget = target;
	}

	@Override
	public void onDisable() {
		lastTarget = null;
		lastAimPoint = null;
		this.locked = null;
		this.current = null;
		SilentRot.clear();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		ClientWorld world = Mc.world();
		if (player == null || world == null) {
			lastTarget = null;
			return;
		}
		if (this.onlyWeapon.getValue() && !isHoldingWeapon(player)) {
			lastTarget = null;
			this.current = null;
			return;
		}
		if (this.onClick.getValue()) {
			if (!Mc.mc().options.attackKey.isPressed() && !Mc.mc().options.useKey.isPressed()) {
				lastTarget = null;
				return;
			}
		}

		Entity target = this.targetLock.getValue() && this.locked != null && isValidTarget(player, this.locked)
			? this.locked
			: findTarget(player, world);

		if (target == null) {
			lastTarget = null;
			lastAimPoint = null;
			if (this.silentAim.getValue()) {
				SilentRot.clear();
			}
			return;
		}

		if (this.current != target) {
			long now = System.currentTimeMillis();
			if (this.current != null && now - this.lastSwitchMs < this.switchDelayMs.getValue() && isValidTarget(player, this.current)) {
				target = this.current;
			} else {
				this.current = target;
				this.lastSwitchMs = now;
			}
		}
		if (this.targetLock.getValue()) {
			this.locked = target;
		}

		Vec3d eye = player.getEyePos();
		Vec3d point = Mc.closestPointOnBox(target.getBoundingBox().expand(this.hitboxPadding.getValue()), eye);
		if (this.prediction.getValue()) {
			Vec3d vel = target.getVelocity();
			double secs = this.predictionTimeMs.getValue() / 1000.0;
			point = point.add(vel.x * secs * 0.55, vel.y * secs * 0.3, vel.z * secs * 0.55);
		}
		lastTarget = target;
		lastAimPoint = point;

		float desiredYaw = Mc.yawTo(eye, point);
		float desiredPitch = Mc.pitchTo(eye, point);
		float currentYaw = this.silentAim.getValue() ? SilentRot.yaw() : player.getYaw();
		float currentPitch = this.silentAim.getValue() ? SilentRot.pitch() : player.getPitch();
		if (this.silentAim.getValue() && !SilentRot.isActive(tickCount())) {
			currentYaw = player.getYaw();
			currentPitch = player.getPitch();
		}

		float dyaw = Mc.angleDifference(desiredYaw, currentYaw);
		float dpitch = desiredPitch - currentPitch;

		double smoothDiv = Math.max(1.0, this.smoothing.getValue());
		float hFactor = (float) (this.horizontalSpeed.getValue() / 100.0 / (smoothDiv * 0.35));
		float vFactor = (float) (this.verticalSpeed.getValue() / 100.0 / (smoothDiv * 0.35));
		if (this.aimMath.is("Smooth")) {
			float curve = 0.55f + 0.45f * (1.0f - Math.min(1.0f, Math.abs(dyaw) / 180.0f));
			hFactor *= curve;
			vFactor *= curve;
		}
		hFactor = MathHelper.clamp(hFactor, 0.0f, 1.0f);
		vFactor = MathHelper.clamp(vFactor, 0.0f, 1.0f);

		float jitterYaw = 0.0f;
		float jitterPitch = 0.0f;
		double rand = this.randomness.getValue();
		if (rand > 0) {
			double scale = rand / 100.0 * 1.6;
			jitterYaw = (float) ((this.random.nextDouble() - 0.5) * 2.0 * scale);
			jitterPitch = (float) ((this.random.nextDouble() - 0.5) * 2.0 * scale);
		}

		float newYaw = MathHelper.wrapDegrees(currentYaw + dyaw * hFactor + jitterYaw);
		float newPitch = currentPitch + (this.verticalRotation.getValue() ? dpitch * vFactor + jitterPitch : 0.0f);
		newPitch = MathHelper.clamp(newPitch, -90.0f, 90.0f);

		if (this.silentAim.getValue()) {
			SilentRot.set(newYaw, newPitch, tickCount());
		} else {
			player.setYaw(newYaw);
			player.setPitch(newPitch);
		}
	}

	private boolean isHoldingWeapon(ClientPlayerEntity player) {
		return io.duskz.client.util.Inv.isWeapon(player.getMainHandStack());
	}

	private boolean isValidTarget(ClientPlayerEntity player, Entity entity) {
		if (entity == null || entity == player || !entity.isAlive() || entity.isRemoved()) {
			return false;
		}
		if (!(entity instanceof LivingEntity)) {
			return false;
		}
		if (player.distanceTo(entity) > this.range.floatValue()) {
			return false;
		}
		if (!this.throughWalls.getValue() && !Mc.hasLineOfSight(entity)) {
			return false;
		}
		return true;
	}

	private Entity findTarget(ClientPlayerEntity player, ClientWorld world) {
		FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance() != null
			? io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class) : null;
		boolean ignoreFriends = friends == null || friends.shouldIgnoreFriends();
		Entity best = null;
		double bestDist = Double.MAX_VALUE;

		Iterable<Entity> candidates;
		if (this.playersOnly.getValue()) {
			java.util.List<PlayerEntity> players = new java.util.ArrayList<>();
			for (PlayerEntity p : world.getPlayers()) {
				players.add(p);
			}
			candidates = new java.util.ArrayList<>(players);
		} else {
			candidates = world.getEntities();
		}

		Vec3d view = player.getRotationVec(1.0f);
		double cosFov = Math.cos(Math.toRadians(Math.min(180.0, this.fov.getValue())));
		for (Entity entity : candidates) {
			if (entity == player || entity.isRemoved() || !entity.isAlive()) {
				continue;
			}
			if (!(entity instanceof LivingEntity living)) {
				continue;
			}
			if (entity instanceof PlayerEntity && ignoreFriends && io.duskz.client.core.ModuleManager.getInstance().isFriend(entity)) {
				continue;
			}
			double dist = player.distanceTo(entity);
			if (dist > this.range.floatValue()) {
				continue;
			}
			Vec3d to = entity.getEyePos().subtract(player.getEyePos());
			double len = to.length();
			if (len < 1.0E-4) {
				continue;
			}
			double dot = view.dotProduct(to.multiply(1.0 / len));
			if (dot < cosFov) {
				continue;
			}
			if (!this.throughWalls.getValue() && !Mc.hasLineOfSight(entity)) {
				continue;
			}
			if (dist < bestDist) {
				bestDist = dist;
				best = entity;
			}
		}
		return best;
	}
}
