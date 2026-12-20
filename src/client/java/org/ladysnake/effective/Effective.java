package org.ladysnake.effective;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import org.ladysnake.effective.index.EffectiveAmbientConditions;
import org.ladysnake.effective.index.EffectiveParticles;
import org.ladysnake.effective.index.EffectiveSounds;
import org.ladysnake.effective.particle.*;
import org.ladysnake.effective.world.WaterfallCloudGenerators;

public class Effective implements ClientModInitializer {
	public static final String MODID = "effective";

	public static int freezeFrames = -1;

	public static SimpleParticleType EYES = new SimpleParticleType(true);
	public static SimpleParticleType WILL_O_WISP = new SimpleParticleType(true);

	public static boolean isNightTime(Level world) {
		long time = world.getDefaultClockTime() % 24000L;
		return time >= 12600L && time <= 23400L;
	}

	public static Identifier id(String string) {
		return Identifier.fromNamespaceAndPath(MODID, string);
	}

	@Override
	public void onInitializeClient() {
		EffectiveAmbientConditions.initialize();
		EffectiveConfig.init(MODID, EffectiveConfig.class);

		EffectiveParticles.initialize();
		EffectiveSounds.initialize();

		EYES = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Effective.id("eyes"), EYES);
		WILL_O_WISP = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Effective.id("will_o_wisp"), WILL_O_WISP);

		ParticleProviderRegistry providers = ParticleProviderRegistry.getInstance();
		providers.register(EffectiveParticles.SPLASH, SplashParticle.Factory::new);
		providers.register(EffectiveParticles.GLOW_SPLASH, GlowSplashParticle.Factory::new);
		providers.register(EffectiveParticles.DROPLET, DropletParticle.Factory::new);
		providers.register(EffectiveParticles.GLOW_DROPLET, GlowDropletParticle.Factory::new);
		providers.register(EffectiveParticles.RIPPLE, RippleParticle.Factory::new);
		providers.register(EffectiveParticles.GLOW_RIPPLE, GlowRippleParticle.Factory::new);
		providers.register(EffectiveParticles.BUBBLE, BubbleParticle.Factory::new);
		providers.register(EffectiveParticles.END_BUBBLE, EndBubbleParticle.Factory::new);
		providers.register(EffectiveParticles.CASCADE, CascadeParticle.Factory::new);
		providers.register(EffectiveParticles.GLOW_CASCADE, GlowCascadeParticle.Factory::new);
		providers.register(EffectiveParticles.MIST, MistParticle.Factory::new);
		providers.register(EffectiveParticles.CHORUS_PETAL, ChorusPetalParticle.Factory::new);
		providers.register(EffectiveParticles.FIREFLY, FireflyParticle.Factory::new);
		providers.register(EYES, EyesParticle.Factory::new);
		providers.register(WILL_O_WISP, WillOWispParticle.Factory::new);

		ClientTickEvents.END_CLIENT_TICK.register(client -> WaterfallCloudGenerators.tick());
		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			WaterfallCloudGenerators.generators.clear();
			WaterfallCloudGenerators.particlesToSpawn.clear();
		});
	}
}

