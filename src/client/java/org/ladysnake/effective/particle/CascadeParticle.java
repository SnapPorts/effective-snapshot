package org.ladysnake.effective.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;

public class CascadeParticle extends SingleQuadParticle {
	private final SpriteSet spriteProvider;

	public CascadeParticle(ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
		super(world, x, y, z, velocityX, velocityY, velocityZ, spriteProvider.first());
		this.spriteProvider = spriteProvider;
		this.setSpriteFromAge(spriteProvider);

		this.xd = velocityX;
		this.yd = velocityY;
		this.zd = velocityZ;

		this.quadSize = 0.6f + world.getRandom().nextFloat() * 0.3f;
		this.lifetime = 15 + world.getRandom().nextInt(10);
		this.quadSize = 1.0f;
		this.lifetime = 10;
	}

	@Override
	protected SingleQuadParticle.Layer getLayer() {
		return SingleQuadParticle.Layer.TRANSLUCENT;
	}

	@Override
	public void tick() {
		this.xo = this.x;
		this.yo = this.y;
		this.zo = this.z;
		super.tick();
		this.setSpriteFromAge(this.spriteProvider);

		if (this.age++ >= this.lifetime) {
			this.remove();
			return;
		if (this.onGround || (this.age > 10 && this.level.getBlockState(BlockPos.containing(this.x, this.y + this.yd, this.z)).getBlock() == Blocks.WATER)) {
			this.xd *= 0.5f;
			this.yd *= 0.5f;
			this.zd *= 0.5f;
		}

		this.setSpriteFromAge(this.spriteProvider);
		this.yd -= 0.015D;
		if (this.level.getBlockState(BlockPos.containing(this.x, this.y + this.yd, this.z)).getBlock() == Blocks.WATER && this.level.getBlockState(BlockPos.containing(this.x, this.y, this.z)).isAir()) {
			this.xd *= 0.9;
			this.yd *= 0.9;
			this.zd *= 0.9;
		}

		this.xd *= 0.95f;
		this.yd -= 0.02f;
		this.zd *= 0.95f;

		this.move(this.xd, this.yd, this.zd);
		this.xd *= 0.92D;
		this.yd *= 0.92D;
		this.zd *= 0.92D;
	}

	@Environment(EnvType.CLIENT)
	public static class Factory implements ParticleProvider<SimpleParticleType> {
		private final SpriteSet spriteProvider;

		public Factory(SpriteSet spriteProvider) {
			this.spriteProvider = spriteProvider;
		}

		@Override
		public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, RandomSource random) {
			return new CascadeParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.spriteProvider);
		}
	}
}
