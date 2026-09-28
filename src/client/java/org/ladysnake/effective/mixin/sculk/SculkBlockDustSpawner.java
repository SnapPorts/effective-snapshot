package org.ladysnake.effective.mixin.sculk;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.ladysnake.effective.EffectiveConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public class SculkBlockDustSpawner {
	@Inject(method = "animateTick", at = @At("HEAD"))
	protected void effective$spawnSculkParticles(BlockState state, Level world, BlockPos pos, RandomSource random, CallbackInfo ci) {
		if (random.nextFloat() <= (EffectiveConfig.sculkDustDensity / 100f) && state.getBlock() == Blocks.SCULK && (world.getBlockState(pos.relative(Direction.UP, 1)).is(Blocks.SCULK_VEIN) || world.getBlockState(pos.relative(Direction.UP, 1)).isAir())) {
		}
	}
}
