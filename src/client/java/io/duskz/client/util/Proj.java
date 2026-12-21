package io.duskz.client.util;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

/**
 * World -> screen projection for 2D ESP-style rendering (boxes, nametags, tracers).
 * Derived from the camera yaw/pitch basis vectors; returns null for points behind the camera.
 */
public final class Proj {
	private Proj() {
	}

	public static final class Projected {
		public final double x;
		public final double y;
		public final double depth;

		Projected(double x, double y, double depth) {
			this.x = x;
			this.y = y;
			this.depth = depth;
		}
	}

	private static double[] basis = null;
	private static Vec3d camPos = null;
	private static double focal = 0;
	private static double halfW, halfH;
	private static int cachedW = -1, cachedH = -1;

	private static void update(int width, int height) {
		if (basis != null && width == cachedW && height == cachedH && camPos != null) {
			// Basis is recomputed per frame anyway via beginFrame; this is just a safety cache key.
		}
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			basis = null;
			return;
		}
		Camera camera = Mc.mc().gameRenderer.getCamera();
		if (camera == null) {
			basis = null;
			return;
		}
		try {
			camPos = ((io.duskz.client.mixin.CameraAccessor) (Object) camera).duskz$getPos();
		} catch (Throwable ignored) {
			camPos = null;
		}
		if (camPos == null) {
			camPos = Mc.player() != null ? Mc.player().getEyePos() : Vec3d.ZERO;
		}
		float yawRad = (float) Math.toRadians(camera.getYaw());
		float pitchRad = (float) Math.toRadians(camera.getPitch());
		double cosP = Math.cos(pitchRad);
		Vec3d forward = new Vec3d(-Math.sin(yawRad) * cosP, -Math.sin(pitchRad), Math.cos(yawRad) * cosP);
		Vec3d right = new Vec3d(-forward.z, 0, forward.x);
		if (right.lengthSquared() < 1.0E-6) {
			right = new Vec3d(1, 0, 0);
		} else {
			right = right.normalize();
		}
		Vec3d up = right.crossProduct(forward);
		basis = new double[] {right.x, right.y, right.z, up.x, up.y, up.z, forward.x, forward.y, forward.z};
		float fov = Mc.mc().options.getFov().getValue().floatValue();
		if (fov <= 0.1f || fov >= 179.0f) {
			fov = 70.0f;
		}
		focal = (height / 2.0) / Math.tan(Math.toRadians(fov / 2.0));
		halfW = width / 2.0;
		halfH = height / 2.0;
		cachedW = width;
		cachedH = height;
	}

	/** Call once per frame before projecting several points. */
	public static void beginFrame(int width, int height) {
		update(width, height);
	}

	public static Projected project(Vec3d worldPos) {
		if (basis == null || worldPos == null || camPos == null) {
			return null;
		}
		double rx = worldPos.x - camPos.x;
		double ry = worldPos.y - camPos.y;
		double rz = worldPos.z - camPos.z;
		double xc = rx * basis[0] + ry * basis[1] + rz * basis[2];
		double yc = rx * basis[3] + ry * basis[4] + rz * basis[5];
		double zc = rx * basis[6] + ry * basis[7] + rz * basis[8];
		if (zc <= 0.08) {
			return null;
		}
		double sx = halfW + xc * focal / zc;
		double sy = halfH - yc * focal / zc;
		return new Projected(sx, sy, zc);
	}

	/** Screen-space rectangle {minX, minY, maxX, maxY} for a world box, or null if behind/unusable. */
	public static double[] projectBox(Box box) {
		if (box == null) {
			return null;
		}
		double minX = Double.MAX_VALUE, minY = Double.MAX_VALUE, maxX = -Double.MAX_VALUE, maxY = -Double.MAX_VALUE;
		boolean any = false;
		double[] xs = {box.minX, box.maxX};
		double[] ys = {box.minY, box.maxY};
		double[] zs = {box.minZ, box.maxZ};
		for (double x : xs) {
			for (double y : ys) {
				for (double z : zs) {
					Projected p = project(new Vec3d(x, y, z));
					if (p == null) {
						continue;
					}
					any = true;
					minX = Math.min(minX, p.x);
					minY = Math.min(minY, p.y);
					maxX = Math.max(maxX, p.x);
					maxY = Math.max(maxY, p.y);
				}
			}
		}
		if (!any) {
			return null;
		}
		return new double[] {minX, minY, maxX, maxY};
	}
}
