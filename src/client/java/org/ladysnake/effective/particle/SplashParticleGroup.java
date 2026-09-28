package org.ladysnake.effective.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.model.Model;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.ParticleGroupRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Unit;

import java.util.ArrayList;
import java.util.List;

public class SplashParticleGroup extends ParticleGroup<SplashParticle> {
	public static final ParticleRenderType SPLASH_RENDER_TYPE = new ParticleRenderType("EFFECTIVE_SPLASH", "ES");

	public SplashParticleGroup(ParticleEngine engine) {
		super(engine);
	}

	@Override
	public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float tickDelta) {
		List<ModelSubmission> submissions = new ArrayList<>(this.particles.size() * 8);
		for (SplashParticle particle : this.particles) {
			particle.extractSubmissions(submissions, camera, tickDelta);
		}
		return new State(submissions);
	}

	public record ModelSubmission(Model<Unit> model, PoseStack poseStack, RenderType renderType, int light, int color) {
	}

	private record State(List<ModelSubmission> submissions) implements ParticleGroupRenderState {
		@Override
		public void submit(SubmitNodeCollector collector, CameraRenderState cameraState) {
			for (ModelSubmission sub : this.submissions) {
				collector.submitModel(
					sub.model(),
					Unit.INSTANCE,
					sub.poseStack(),
					sub.renderType(),
					sub.light(),
					OverlayTexture.NO_OVERLAY,
					sub.color(),
					null,
					0
				);
			}
		}
	}
}

