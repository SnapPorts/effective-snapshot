package org.ladysnake.effective.settings;

import com.google.common.collect.ImmutableMap;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import org.ladysnake.effective.settings.data.FireflySpawnSetting;

import java.awt.*;

public class SpawnSettings {
	public static float LOW = 0.01f;
	public static float MEDIUM = 0.05f;
	public static float HIGH = 0.1f;

	public static final ImmutableMap<ResourceKey<Biome>, FireflySpawnSetting> FIREFLIES = ImmutableMap.<ResourceKey<Biome>, FireflySpawnSetting>builder()
		.put(Biomes.PLAINS, new FireflySpawnSetting(LOW, new Color(0x91BD59)))
		.put(Biomes.SUNFLOWER_PLAINS, new FireflySpawnSetting(LOW, new Color(0x91BD59)))
		.put(Biomes.OLD_GROWTH_PINE_TAIGA, new FireflySpawnSetting(LOW, new Color(0xBFFF00)))
		.put(Biomes.OLD_GROWTH_SPRUCE_TAIGA, new FireflySpawnSetting(LOW, new Color(0xBFFF00)))
		.put(Biomes.TAIGA, new FireflySpawnSetting(LOW, new Color(0xBFFF00)))
		.put(Biomes.FOREST, new FireflySpawnSetting(MEDIUM, new Color(0xBFFF00)))
		.put(Biomes.FLOWER_FOREST, new FireflySpawnSetting(MEDIUM, new Color(0xFF7FED)))
		.put(Biomes.BIRCH_FOREST, new FireflySpawnSetting(MEDIUM, new Color(0xE4FF00)))
		.put(Biomes.DARK_FOREST, new FireflySpawnSetting(MEDIUM, new Color(0x006900)))
		.put(Biomes.OLD_GROWTH_BIRCH_FOREST, new FireflySpawnSetting(MEDIUM, new Color(0xE4FF00)))
		.put(Biomes.JUNGLE, new FireflySpawnSetting(MEDIUM, new Color(0x00FF21)))
		.put(Biomes.SPARSE_JUNGLE, new FireflySpawnSetting(MEDIUM, new Color(0x00FF21)))
		.put(Biomes.BAMBOO_JUNGLE, new FireflySpawnSetting(MEDIUM, new Color(0x00FF21)))
		.put(Biomes.LUSH_CAVES, new FireflySpawnSetting(MEDIUM, new Color(0xF2B646)))
		.put(Biomes.SWAMP, new FireflySpawnSetting(HIGH, new Color(0xBFFF00)))
		.put(Biomes.MANGROVE_SWAMP, new FireflySpawnSetting(HIGH, new Color(0xBFFF00)))
		.put(ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("mariposa", "redwood_forest")), new FireflySpawnSetting(MEDIUM, new Color(0xBFFF00)))
		.build();
}
