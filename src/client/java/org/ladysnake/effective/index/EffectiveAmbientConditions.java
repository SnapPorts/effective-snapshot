package org.ladysnake.effective.index;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biomes;
import org.ladysnake.effective.Effective;
import org.ladysnake.effective.sound.AmbientCondition;
import org.ladysnake.effective.utils.EffectiveUtils;

import java.util.HashSet;
import java.util.Set;

public class EffectiveAmbientConditions {
	public static final Set<AmbientCondition> INSTANCE = new HashSet<>();

	public static void initialize() {
		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_BEES, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_FLORAL) && !Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_BIRDS, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_FOREST) && !Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_CICADAS, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_SAVANNA) && !Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_CRICKETS, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && ((world.getBiome(pos).is(ConventionalBiomeTags.IS_TEMPERATE) && !world.getBiome(pos).is(ConventionalBiomeTags.IS_SWAMP)) || world.getBiome(pos).is(ConventionalBiomeTags.IS_FLORAL)) && Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_FROGS_AND_CRICKETS, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_SWAMP) && Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_JUNGLE_DAY, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_JUNGLE) && !Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_JUNGLE_NIGHT, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_JUNGLE) && Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_MANGROVE_BIRDS, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(Biomes.MANGROVE_SWAMP) && !Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_ANIMAL_OWLS, AmbientCondition.Type.ANIMAL,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_FOREST) && Effective.isNightTime(world)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_FOLIAGE_CAVE_LEAVES, AmbientCondition.Type.FOLIAGE,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && world.getBiome(pos).is(Biomes.LUSH_CAVES)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_FOLIAGE_LEAVES, AmbientCondition.Type.FOLIAGE,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && (world.getBiome(pos).is(ConventionalBiomeTags.IS_FOREST) || world.getBiome(pos).is(ConventionalBiomeTags.IS_FLORAL) || world.getBiome(pos).is(ConventionalBiomeTags.IS_SWAMP) || world.getBiome(pos).is(ConventionalBiomeTags.IS_JUNGLE) || world.getBiome(pos).is(Biomes.WOODED_BADLANDS))));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WATER_DRIPSTONE_CAVES, AmbientCondition.Type.WATER,
			(world, pos, player) -> {
				if (EffectiveUtils.isInOverworld(world, pos)) {
					if (EffectiveUtils.isInCave(world, pos)) {
						BlockPos.MutableBlockPos mutable = pos.mutable();
						int startY = mutable.getY();
						for (int y = startY; y <= startY + 20; y += 5) {
							mutable.setY(y);
							if (world.getBiome(mutable).is(Biomes.DRIPSTONE_CAVES)) {
								return true;
							}
						}
						return false;
					} else return world.getBiome(pos).is(Biomes.DRIPSTONE_CAVES);
				} else return false;
			}));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WATER_LUSH_CAVES, AmbientCondition.Type.WATER,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && world.getBiome(pos).is(Biomes.LUSH_CAVES)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WATER_RIVER, AmbientCondition.Type.WATER,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_RIVER)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WATER_WAVES, AmbientCondition.Type.WATER,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && (world.getBiome(pos).is(ConventionalBiomeTags.IS_BEACH) || world.getBiome(pos).is(ConventionalBiomeTags.IS_OCEAN))));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_ARID, AmbientCondition.Type.WIND,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && (world.getBiome(pos).is(ConventionalBiomeTags.IS_DESERT) || world.getBiome(pos).is(ConventionalBiomeTags.IS_BADLANDS))));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_CAVE, AmbientCondition.Type.WIND,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && EffectiveUtils.isInCave(world, pos) && !world.getBiome(pos).is(Biomes.DEEP_DARK)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_COLD, AmbientCondition.Type.WIND,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && (world.getBiome(pos).is(ConventionalBiomeTags.IS_COLD) || world.getBiome(pos).is(ConventionalBiomeTags.IS_MOUNTAIN_SLOPE)) && !world.getBiome(pos).is(ConventionalBiomeTags.IS_MOUNTAIN_PEAK)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_DEEP_DARK, AmbientCondition.Type.WIND,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && world.getBiome(pos).is(Biomes.DEEP_DARK)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_END, AmbientCondition.Type.WIND,
			(world, pos, player) -> world.getBiome(pos).is(ConventionalBiomeTags.IS_END)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_MOUNTAINS, AmbientCondition.Type.WIND,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && world.getBiome(pos).is(ConventionalBiomeTags.IS_MOUNTAIN_PEAK)));

		INSTANCE.add(new AmbientCondition(EffectiveSounds.AMBIENT_WIND_TEMPERATE, AmbientCondition.Type.WIND,
			(world, pos, player) -> EffectiveUtils.isInOverworld(world, pos) && !EffectiveUtils.isInCave(world, pos) && (world.getBiome(pos).is(ConventionalBiomeTags.IS_TEMPERATE) || world.getBiome(pos).is(ConventionalBiomeTags.IS_FLORAL) || world.getBiome(pos).is(ConventionalBiomeTags.IS_SAVANNA) || world.getBiome(pos).is(ConventionalBiomeTags.IS_JUNGLE) || world.getBiome(pos).is(ConventionalBiomeTags.IS_SWAMP) || world.getBiome(pos).is(ConventionalBiomeTags.IS_MUSHROOM))));
	}
}
