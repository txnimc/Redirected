package toni.redirected.mixin.net.minecraft.world.level.levelgen.blending;

//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.levelgen.blending.Blender.class)
public abstract class BlenderMixin {
    @Redirect(method = "addAroundOldChunksCarvingMaskFilter(Lnet/minecraft/world/level/WorldGenLevel;Lnet/minecraft/world/level/chunk/ProtoChunk;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/GenerationStep$Carving;values()[Lnet/minecraft/world/level/levelgen/GenerationStep$Carving;"))
    private static net.minecraft.world.level.levelgen.GenerationStep.Carving[] redirectGenerationStepCarvings() {
        return CommonValues.GENERATION_STEP_CARVINGS;
    }
}
*///?}
