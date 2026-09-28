package org.ladysnake.effective;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;

public class EffectiveConfig {
	public static boolean splashes = true;
	public static float splashThreshold = 0.3f;
	public static int flowingWaterSplashingDensity = 50;
	public static boolean cascades = true;
	public static float cascadeCloudDensity = 2.5f;
	public static float cascadeMistDensity = 1f;
	public static boolean shouldFlowingWaterSpawnParticlesOnFirstTick = true;
	public static float lapisBlockUpdateParticleChance = 1f;
	public static int rainRippleDensity = 1;
	public static boolean glowingPlankton = true;
	public static boolean underwaterOpenChestBubbles = true;
	public static ChestsOpenOptions underwaterChestsOpenRandomly = ChestsOpenOptions.ON_SOUL_SAND;

	public static GlowSquidHypnoOptions glowSquidHypnotize = GlowSquidHypnoOptions.ATTRACT;
	public static TrailOptions allayTrails = TrailOptions.BOTH;
	public static boolean goldenAllays = true;

	public static float screenShakeIntensity = 1f;
	public static boolean wardenScreenShake = true;
	public static boolean sonicBoomScreenShake = true;
	public static boolean ravagerScreenShake = true;
	public static boolean dragonScreenShake = true;

	public static float fireflyDensity = 1f;
	public static float chorusPetalDensity = 1f;
	public static float willOWispDensity = 1f;
	public static EyesInTheDarkOptions eyesInTheDark = EyesInTheDarkOptions.HALLOWEEN;

	public static boolean improvedFireballs = true;
	public static boolean improvedDragonFireballsAndBreath = true;
	public static boolean improvedGlowSquidParticles = true;
	public static TrailOptions spectralArrowTrails = TrailOptions.BOTH;

	public static float sculkDustDensity = 100f;
	public static CosmeticsOptions cosmetics = CosmeticsOptions.ENABLE;
	public static boolean ultrakill = false;

	public static int cascadeSoundsVolume = 30;
	public static int cascadeSoundDistanceBlocks = 100;
	public static int windAmbienceVolume = 100;
	public static int waterAmbienceVolume = 100;
	public static int foliageAmbienceVolume = 100;
	public static int animalAmbienceVolume = 100;

	public static boolean glowSquidDynamicLights = true;
	public static boolean allayDynamicLights = true;
	public static boolean fireflyDynamicLights = true;

	public static float randomBlockDisplayTicksFrequencyMultiplier = 1f;
	public static int randomBlockDisplayTicksDistanceClose = 16;
	public static int randomBlockDisplayTicksDistanceFar = 32;

	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	public static void init(String modId, Class<?> configClass) {
		Path path = FabricLoader.getInstance().getConfigDir().resolve(modId + ".json");
		if (Files.exists(path)) {
			try (Reader reader = Files.newBufferedReader(path)) {
				JsonObject obj = GSON.fromJson(reader, JsonObject.class);
				if (obj != null) {
					for (Field field : configClass.getDeclaredFields()) {
						if (Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers())) {
							if (obj.has(field.getName())) {
								Object val = GSON.fromJson(obj.get(field.getName()), field.getType());
								if (val != null) {
									field.set(null, val);
								}
							}
						}
					}
				}
			} catch (Exception ignored) {
			}
		} else {
			save(modId, configClass);
		}
	}

	public static void save(String modId, Class<?> configClass) {
		Path path = FabricLoader.getInstance().getConfigDir().resolve(modId + ".json");
		try {
			JsonObject obj = new JsonObject();
			for (Field field : configClass.getDeclaredFields()) {
				if (Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers())) {
					obj.add(field.getName(), GSON.toJsonTree(field.get(null)));
				}
			}
			try (Writer writer = Files.newBufferedWriter(path)) {
				GSON.toJson(obj, writer);
			}
		} catch (Exception ignored) {
		}
	}

	public static boolean shouldGlowSquidsHypnotize() {
		return glowSquidHypnotize == GlowSquidHypnoOptions.ATTRACT || glowSquidHypnotize == GlowSquidHypnoOptions.VISUAL;
	}

	public static boolean shouldDisplayCosmetics() {
		return cosmetics == CosmeticsOptions.ENABLE || cosmetics == CosmeticsOptions.FIRST_PERSON;
	}

	public enum TrailOptions {
		BOTH, TRAIL, TWINKLE, NONE
	}

	public enum ChestsOpenOptions {
		ON_SOUL_SAND, RANDOMLY, NEVER
	}

	public enum GlowSquidHypnoOptions {
		ATTRACT, VISUAL, NEVER
	}

	public enum EyesInTheDarkOptions {
		HALLOWEEN, ALWAYS, NEVER
	}

	public enum CosmeticsOptions {
		ENABLE, FIRST_PERSON, DISABLE
	}
}
