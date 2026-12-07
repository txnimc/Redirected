package toni.redirected.mixin.net.minecraft.world.level.levelgen.structure.templatesystem;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.levelgen.structure.templatesystem.BlockAgeProcessor.class)
public abstract class BlockAgeProcessorMixin {
    @Redirect(method = "getRandomFacingStairs(Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/level/block/Block;)Lnet/minecraft/world/level/block/state/BlockState;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/properties/Half;values()[Lnet/minecraft/world/level/block/state/properties/Half;"))
    private static net.minecraft.world.level.block.state.properties.Half[] redirectHalves() {
        return CommonValues.HALVES;
    }
}
