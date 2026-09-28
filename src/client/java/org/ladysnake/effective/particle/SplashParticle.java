package org.ladysnake.effective.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.model.Model;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Unit;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.ladysnake.effective.Effective;
import org.ladysnake.effective.index.EffectiveParticles;
import org.ladysnake.effective.particle.types.SplashParticleType;
import org.ladysnake.effective.render.entity.model.SplashBottomModel;
import org.ladysnake.effective.render.entity.model.SplashBottomRimModel;
import org.ladysnake.effective.render.entity.model.SplashModel;
import org.ladysnake.effective.render.entity.model.SplashRimModel;
import org.ladysnake.effective.utils.EffectiveUtils;

public class SplashParticle extends SingleQuadParticle {
	public float widthMultiplier = 1.0f;
	public float heightMultiplier = 1.0f;
	public int wave1End = 12;
	public int wave2Start = 7;
	public int wave2End = 24;
	private final SpriteSet spriteProvider;
import java.util.List;

	protected SplashParticle(ClientLevel world, double x, double y, double z, SpriteSet spriteProvider) {
		super(world, x, y, z, 0, 0, 0, spriteProvider.first());
		this.spriteProvider = spriteProvider;
		this.xd = 0;
		this.yd = 0;
		this.zd = 0;
		this.lifetime = 24;
		this.quadSize = 0.5f;
public class SplashParticle extends Particle {
	static final int MAX_FRAME = 12;
	private static final Vector3f WAVE_1_SCALE = new Vector3f(1.0f, 1.0f, 1.0f);
	private static final Vector3f WAVE_2_SCALE = new Vector3f(0.5f, 2.0f, 0.5f);

	public float widthMultiplier;
	public float heightMultiplier;
	public int wave1End;
	public int wave2Start;
	public int wave2End;
	public int waterColor = -1;
	final Model<Unit> waveModel;
	final Model<Unit> waveBottomModel;
	final Model<Unit> waveRimModel;
	final Model<Unit> waveBottomRimModel;
	final BlockPos blockPos;

	protected SplashParticle(ClientLevel world, double x, double y, double z) {
		super(world, x, y, z);
		this.waveModel = new SplashModel(SplashModel.createBodyLayer().bakeRoot());
		this.waveBottomModel = new SplashBottomModel(SplashBottomModel.createBodyLayer().bakeRoot());
		this.waveRimModel = new SplashRimModel(SplashRimModel.createBodyLayer().bakeRoot());
		this.waveBottomRimModel = new SplashBottomRimModel(SplashBottomRimModel.createBodyLayer().bakeRoot());
		this.gravity = 0.0F;
		this.widthMultiplier = 0.0F;
		this.heightMultiplier = 0.0F;
		this.wave1End = 12;
		this.wave2Start = 7;
		this.wave2End = 24;
		this.blockPos = BlockPos.containing(x, y, z);
	}

	@Override
	protected SingleQuadParticle.Layer getLayer() {
		return SingleQuadParticle.Layer.TRANSLUCENT;
	public ParticleRenderType getGroup() {
		return SplashParticleGroup.SPLASH_RENDER_TYPE;
	}

	public ParticleOptions getDropletParticle() {
		return EffectiveParticles.DROPLET;
	public void extractSubmissions(List<SplashParticleGroup.ModelSubmission> submissions, Camera camera, float tickDelta) {
		if (this.age <= this.wave1End) {
			int frame = Math.round(((float) this.age / (float) this.wave1End) * MAX_FRAME);
			drawSplash(submissions, frame, camera, tickDelta, WAVE_1_SCALE);
		}
		if (this.age >= this.wave2Start) {
			int frame = Math.round(((float) (this.age - this.wave2Start) / (float) (this.wave2End - this.wave2Start)) * MAX_FRAME);
			drawSplash(submissions, frame, camera, tickDelta, WAVE_2_SCALE);
		}
	}

	private void drawSplash(List<SplashParticleGroup.ModelSubmission> submissions, int frame, Camera camera, float tickDelta, Vector3f multiplier) {
		if (this.waterColor == -1) {
			this.waterColor = BiomeColors.getAverageWaterColor(this.level, BlockPos.containing(this.x, this.y, this.z)) | 0xFF000000;
		}

		int clampedFrame = Mth.clamp(frame, 0, MAX_FRAME);
		Identifier texture = Effective.id("textures/entity/splash/splash_" + clampedFrame + ".png");
		RenderType layer = RenderTypes.entityTranslucent(texture);
		Identifier rimTexture = Effective.id("textures/entity/splash/splash_rim_" + clampedFrame + ".png");
		RenderType rimLayer = RenderTypes.entityTranslucent(rimTexture);

		PoseStack modelMatrix = getMatrixStackFromCamera(camera, tickDelta);
		modelMatrix.scale(this.widthMultiplier * multiplier.x(), -this.heightMultiplier * multiplier.y(), this.widthMultiplier * multiplier.z());
		modelMatrix.translate(0.0F, -1.0F, 0.0F);

		PoseStack modelBottomMatrix = getMatrixStackFromCamera(camera, tickDelta);
		modelBottomMatrix.scale(this.widthMultiplier * multiplier.x(), this.heightMultiplier * multiplier.y(), this.widthMultiplier * multiplier.z());
		modelBottomMatrix.translate(0.0F, 0.001F, 0.0F);

		int light = this.getLightCoords(tickDelta);
		int rimLight = this.getRimBrightness(tickDelta);
		int rimColor = this.getRimColor(this.blockPos);

		submissions.add(new SplashParticleGroup.ModelSubmission(this.waveModel, modelMatrix, layer, light, this.waterColor));
		submissions.add(new SplashParticleGroup.ModelSubmission(this.waveBottomModel, modelBottomMatrix, layer, light, this.waterColor));
		submissions.add(new SplashParticleGroup.ModelSubmission(this.waveRimModel, modelMatrix, rimLayer, rimLight, rimColor));
		submissions.add(new SplashParticleGroup.ModelSubmission(this.waveBottomRimModel, modelBottomMatrix, rimLayer, rimLight, rimColor));
	}

	private PoseStack getMatrixStackFromCamera(Camera camera, float tickDelta) {
		Vec3 cameraPos = camera.position();
		float dx = (float) (Mth.lerp(tickDelta, this.xo, this.x) - cameraPos.x());
		float dy = (float) (Mth.lerp(tickDelta, this.yo, this.y) - cameraPos.y());
		float dz = (float) (Mth.lerp(tickDelta, this.zo, this.z) - cameraPos.z());

		PoseStack poseStack = new PoseStack();
		poseStack.translate(dx, dy, dz);
		return poseStack;
	}

	@Override
	public void tick() {
		if (this.widthMultiplier == 0.0F) {
			this.remove();
			return;
		}

		this.xo = this.x;
		this.yo = this.y;
		this.zo = this.z;

		this.widthMultiplier *= 1.03F;

		if (this.age++ >= this.wave2End) {
			this.remove();
			return;
		}

		this.setSpriteFromAge(this.spriteProvider);

		if (this.age == 1) {
			for (int i = 0; i < this.widthMultiplier * 10f; i++) {
			for (int i = 0; i < this.widthMultiplier * 10.0F; i++) {
				this.level.addParticle(
					this.getDropletParticle(),
					this.x + EffectiveUtils.getRandomFloatOrNegative(this.random) * this.widthMultiplier / 5f,
					this.x + (EffectiveUtils.getRandomFloatOrNegative(this.random) * this.widthMultiplier / 5.0F),
					this.y,
					this.z + EffectiveUtils.getRandomFloatOrNegative(this.random) * this.widthMultiplier / 5f,
					EffectiveUtils.getRandomFloatOrNegative(this.random) / 5f * this.widthMultiplier / 2.5f,
					this.random.nextFloat() * this.heightMultiplier + 0.1f,
					EffectiveUtils.getRandomFloatOrNegative(this.random) / 5f * this.widthMultiplier / 2.5f
					this.z + (EffectiveUtils.getRandomFloatOrNegative(this.random) * this.widthMultiplier / 5.0F),
					EffectiveUtils.getRandomFloatOrNegative(this.random) / 5.0F * this.widthMultiplier / 2.5F,
					this.random.nextFloat() / 10.0F + this.heightMultiplier / 2.8F,
					EffectiveUtils.getRandomFloatOrNegative(this.random) / 5.0F * this.widthMultiplier / 2.5F
				);
			}
		} else if (this.age == this.wave2Start) {
			for (int i = 0; i < this.widthMultiplier * 5.0F; i++) {
				this.level.addParticle(
					this.getDropletParticle(),
					this.x + (EffectiveUtils.getRandomFloatOrNegative(this.random) * this.widthMultiplier / 5.0F * 0.5F),
					this.y,
					this.z + (EffectiveUtils.getRandomFloatOrNegative(this.random) * this.widthMultiplier / 5.0F * 0.5F),
					EffectiveUtils.getRandomFloatOrNegative(this.random) / 10.0F * this.widthMultiplier / 5.0F,
					this.random.nextFloat() / 10.0F + this.heightMultiplier / 2.2F,
					EffectiveUtils.getRandomFloatOrNegative(this.random) / 10.0F * this.widthMultiplier / 5.0F
				);
			}
		}
	}

	public int getRimBrightness(float tickDelta) {
		return this.getLightCoords(tickDelta);
	}

	public int getRimColor(BlockPos pos) {
		return 0xFFFFFFFF;
	}

	public ParticleOptions getDropletParticle() {
		return EffectiveParticles.DROPLET;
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
			SplashParticle instance = new SplashParticle(world, x, y, z, this.spriteProvider);
			SplashParticle instance = new SplashParticle(world, x, y, z);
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
