package org.ladysnake.effective.world;

import net.minecraft.world.entity.animal.squid.GlowSquid;

import java.util.HashSet;
import java.util.Set;

public class RenderedHypnotizingEntities {
	public static final Set<GlowSquid> GLOWSQUIDS = new HashSet<>();
	public static double lookIntensity = 0;
	public static double lookIntensityGoal = 0;
	public static int lockedIntensityTimer = -1;
}
