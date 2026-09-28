package org.ladysnake.effective.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.joml.Quaternionf;
import org.ladysnake.effective.utils.EffectiveUtils;

public class ChorusPetalParticle extends SingleQuadParticle {
	protected final float rotationFactor;
	protected boolean isInAir = true;

	public ChorusPetalParticle(ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
		super(world, x, y, z, velocityX, velocityY, velocityZ, spriteProvider.get(world.getRandom()));

		this.quadSize *= 1f + this.random.nextFloat();
		this.lifetime = 300 + this.random.nextInt(60);
		this.hasPhysics = true;

		this.yd = velocityY - 0.05D - this.random.nextFloat() / 20f;
		this.xd = velocityX + EffectiveUtils.getRandomFloatOrNegative(this.random) / 30f;
		this.zd = velocityZ + EffectiveUtils.getRandomFloatOrNegative(this.random) / 30f;

		this.rotationFactor = EffectiveUtils.getRandomFloatOrNegative(world.getRandom()) * 0.1F;
		this.roll = this.random.nextFloat() * 6.2831855f;
		this.oRoll = this.roll;
	}

	@Override
	protected SingleQuadParticle.Layer getLayer() {
		return SingleQuadParticle.Layer.TRANSLUCENT;
	}

	@Override
	protected int getLightCoords(float tint) {
		return 0xF000F0;
	}

	@Override
	public void tick() {
		this.xo = this.x;
		this.yo = this.y;
		this.zo = this.z;
		this.oRoll = this.roll;

		if (this.age++ >= this.lifetime) {
			this.remove();
			return;
		}

		if (this.onGround) {
			this.isInAir = false;
			this.xd = 0;
			this.yd = 0;
			this.zd = 0;
		} else {
			this.roll += this.rotationFactor;
			this.move(this.xd, this.yd, this.zd);
		}
	}

	@Override
	public void extract(QuadParticleRenderState state, Camera camera, float tickDelta) {
		if (this.isInAir) {
			super.extract(state, camera, tickDelta);
		} else {
			Quaternionf quaternionf = new Quaternionf();
			quaternionf.rotationYXZ(0f, (float) Math.toRadians(-90f), this.roll);
			this.extractRotatedQuad(state, camera, quaternionf, tickDelta);
		}
	}

	@Environment(EnvType.CLIENT)
	public static class Factory implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteProvider;

		public Factory(SpriteSet spriteProvider) {
			this.spriteProvider = spriteProvider;
		}

		@Override
		public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, RandomSource random) {
			return new ChorusPetalParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.spriteProvider);
		}
	}
}
