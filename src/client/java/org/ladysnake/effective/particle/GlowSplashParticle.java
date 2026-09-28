package org.ladysnake.effective.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.ladysnake.effective.index.EffectiveParticles;
import org.ladysnake.effective.particle.types.SplashParticleType;
import org.ladysnake.effective.utils.EffectiveUtils;

import java.awt.*;

public class GlowSplashParticle extends SplashParticle {
	protected GlowSplashParticle(ClientLevel world, double x, double y, double z, SpriteSet spriteProvider) {
		super(world, x, y, z, spriteProvider);
		Color glowingWaterColor = EffectiveUtils.getGlowingWaterColor(world, BlockPos.containing(x, y, z));
		this.rCol = glowingWaterColor.getRed() / 255f;
		this.gCol = glowingWaterColor.getGreen() / 255f;
		this.bCol = glowingWaterColor.getBlue() / 255f;
	protected GlowSplashParticle(ClientLevel world, double x, double y, double z) {
		super(world, x, y, z);
	}

	@Override
	protected int getLightCoords(float tint) {
	public int getRimBrightness(float tickDelta) {
		return 0xF000F0;
	}

	@Override
	public int getRimColor(BlockPos pos) {
		return EffectiveUtils.getGlowingWaterColor(this.level, pos).getRGB();
	}

	@Override
	public ParticleOptions getDropletParticle() {
		return EffectiveParticles.GLOW_DROPLET;
	}

	@Environment(EnvType.CLIENT)
	public static class Factory implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteProvider;

		public Factory(SpriteSet spriteProvider) {
			this.spriteProvider = spriteProvider;
		public Factory(SpriteSet ignored) {
		}

		@Override
		public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, RandomSource random) {
			GlowSplashParticle instance = new GlowSplashParticle(world, x, y, z, this.spriteProvider);
			GlowSplashParticle instance = new GlowSplashParticle(world, x, y, z);
			if (parameters instanceof SplashParticleType splashParameters && splashParameters.initialData != null) {
				final float width = (float) splashParameters.initialData.width() * 2;
				final float width = (float) splashParameters.initialData.width() * 2.0F;
				instance.widthMultiplier = width;
				instance.heightMultiplier = (float) splashParameters.initialData.velocityY() * width;
				instance.wave1End = 10 + Math.round(width * 1.2f);
				instance.wave2Start = 6 + Math.round(width * 0.7f);
				instance.wave2End = 20 + Math.round(width * 2.4f);
				instance.wave1End = 10 + Math.round(width * 1.2F);
				instance.wave2Start = 6 + Math.round(width * 0.7F);
				instance.wave2End = 20 + Math.round(width * 2.4F);
				instance.lifetime = instance.wave2End;
				instance.quadSize = Math.max(0.35f, width * 0.45f);
			}
			return instance;
		}
	}
}
