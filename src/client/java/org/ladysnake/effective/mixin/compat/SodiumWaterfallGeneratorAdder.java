package org.ladysnake.effective.mixin.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.ladysnake.effective.world.WaterfallCloudGenerators;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.DefaultFluidRenderer", remap = false)
public class SodiumWaterfallGeneratorAdder {
	@Inject(method = "render", at = @At("HEAD"), remap = false, require = 0)
	private void effective$addWaterfallGenerator(
		@Coerce Object level,
		BlockState blockState,
		FluidState fluidState,
		BlockPos blockPos,
		BlockPos offset,
		@Coerce Object collector,
		@Coerce Object meshBuilder,
		@Coerce Object material,
		@Coerce Object colorProvider,
		@Coerce Object sprites,
		CallbackInfo ci
	) {
		WaterfallCloudGenerators.addGenerator(fluidState, blockPos.immutable());
	}
}

