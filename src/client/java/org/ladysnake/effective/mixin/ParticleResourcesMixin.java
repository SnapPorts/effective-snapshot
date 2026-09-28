package org.ladysnake.effective.mixin;

import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import org.ladysnake.effective.Effective;
import org.ladysnake.effective.index.EffectiveParticles;
import org.ladysnake.effective.particle.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleResources.class)
public abstract class ParticleResourcesMixin {
	@Shadow
	public abstract <T extends ParticleOptions> void register(ParticleType<T> type, ParticleResources.SpriteParticleRegistration<T> registration);

	@Inject(method = "registerProviders", at = @At("TAIL"))
	private void effective$registerProviders(CallbackInfo ci) {
		this.register(EffectiveParticles.SPLASH, SplashParticle.Factory::new);
		this.register(EffectiveParticles.GLOW_SPLASH, GlowSplashParticle.Factory::new);
		this.register(EffectiveParticles.DROPLET, DropletParticle.Factory::new);
		this.register(EffectiveParticles.GLOW_DROPLET, GlowDropletParticle.Factory::new);
		this.register(EffectiveParticles.RIPPLE, RippleParticle.Factory::new);
		this.register(EffectiveParticles.GLOW_RIPPLE, GlowRippleParticle.Factory::new);
		this.register(EffectiveParticles.BUBBLE, BubbleParticle.Factory::new);
		this.register(EffectiveParticles.END_BUBBLE, EndBubbleParticle.Factory::new);
		this.register(EffectiveParticles.CASCADE, CascadeParticle.Factory::new);
		this.register(EffectiveParticles.GLOW_CASCADE, GlowCascadeParticle.Factory::new);
		this.register(EffectiveParticles.MIST, MistParticle.Factory::new);
		this.register(EffectiveParticles.CHORUS_PETAL, ChorusPetalParticle.Factory::new);
		this.register(EffectiveParticles.FIREFLY, FireflyParticle.Factory::new);
		this.register(Effective.EYES, EyesParticle.Factory::new);
		this.register(Effective.WILL_O_WISP, WillOWispParticle.Factory::new);
	}
}
