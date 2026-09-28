package org.ladysnake.effective.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.level.ParticlesRenderState;
import org.ladysnake.effective.particle.SplashParticleGroup;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(ParticleEngine.class)
public class ParticleEngineMixin {
	@Shadow
	@Final
	private Map<ParticleRenderType, ParticleGroup<?>> particles;

	@Inject(method = "createParticleGroup", at = @At("HEAD"), cancellable = true)
	private void effective$createSplashParticleGroup(ParticleRenderType type, CallbackInfoReturnable<ParticleGroup<?>> cir) {
		if (type == SplashParticleGroup.SPLASH_RENDER_TYPE) {
			cir.setReturnValue(new SplashParticleGroup((ParticleEngine) (Object) this));
		}
	}

	@Inject(method = "extract", at = @At("TAIL"))
	private void effective$extractSplashParticles(ParticlesRenderState particlesRenderState, Frustum frustum, Camera camera, float tickDelta, CallbackInfo ci) {
		ParticleGroup<?> group = this.particles.get(SplashParticleGroup.SPLASH_RENDER_TYPE);
		if (group != null && !group.isEmpty()) {
			particlesRenderState.add(group.extractRenderState(frustum, camera, tickDelta));
		}
	}
}

