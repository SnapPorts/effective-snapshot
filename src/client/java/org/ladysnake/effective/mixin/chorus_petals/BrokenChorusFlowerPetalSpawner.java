package org.ladysnake.effective.mixin.chorus_petals;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.ladysnake.effective.EffectiveConfig;
import org.ladysnake.effective.index.EffectiveParticles;
import org.ladysnake.effective.utils.EffectiveUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class BrokenChorusFlowerPetalSpawner {
	@Shadow
	public abstract void addParticle(ParticleOptions parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ);

	@Inject(method = "addDestroyBlockEffect", at = @At(value = "RETURN"))
	public void addBlockBreakParticles(BlockPos pos, BlockState state, CallbackInfo ci) {
		if (state.getBlock() == Blocks.CHORUS_FLOWER) {
			RandomSource random = ((ClientLevel) (Object) this).getRandom();
			for (int i = 0; i < (6 - state.getValue(ChorusFlowerBlock.AGE)) * (EffectiveConfig.chorusPetalDensity * 10f); i++) {
				this.addParticle(
					EffectiveParticles.CHORUS_PETAL,
					(double) pos.getX() + 0.5,
					(double) pos.getY() + 0.5,
					(double) pos.getZ() + 0.5,
					EffectiveUtils.getRandomFloatOrNegative(random) / 10f,
					EffectiveUtils.getRandomFloatOrNegative(random) / 10f,
					EffectiveUtils.getRandomFloatOrNegative(random) / 10f
				);
			}
		}
	}
}
