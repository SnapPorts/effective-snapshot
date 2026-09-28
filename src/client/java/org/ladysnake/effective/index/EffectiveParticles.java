package org.ladysnake.effective.index;

import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import org.ladysnake.effective.Effective;
import org.ladysnake.effective.particle.types.SplashParticleType;

import java.util.LinkedHashMap;
import java.util.Map;

public interface EffectiveParticles {
	Map<ParticleType<?>, Identifier> PARTICLES = new LinkedHashMap<>();

	SplashParticleType SPLASH = create("splash", new SplashParticleType(true));
	SplashParticleType GLOW_SPLASH = create("glow_splash", new SplashParticleType(true));
	SimpleParticleType DROPLET = create("droplet", new SimpleParticleType(true));
	SimpleParticleType GLOW_DROPLET = create("glow_droplet", new SimpleParticleType(true));
	SimpleParticleType RIPPLE = create("ripple", new SimpleParticleType(true));
	SimpleParticleType GLOW_RIPPLE = create("glow_ripple", new SimpleParticleType(true));
	SimpleParticleType BUBBLE = create("bubble", new SimpleParticleType(true));
	SimpleParticleType END_BUBBLE = create("end_bubble", new SimpleParticleType(true));
	SimpleParticleType CASCADE = create("cascade", new SimpleParticleType(true));
	SimpleParticleType GLOW_CASCADE = create("glow_cascade", new SimpleParticleType(true));
	SimpleParticleType MIST = create("mist", new SimpleParticleType(true));
	SimpleParticleType CHORUS_PETAL = create("chorus_petal", new SimpleParticleType(true));
	SimpleParticleType FIREFLY = create("firefly", new SimpleParticleType(true));

	static void initialize() {
		PARTICLES.keySet().forEach(particle -> Registry.register(BuiltInRegistries.PARTICLE_TYPE, PARTICLES.get(particle), particle));
	}

	private static <T extends ParticleType<?>> T create(String name, T particle) {
		PARTICLES.put(particle, Effective.id(name));
		return particle;
	}
}
