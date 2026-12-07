package toni.redirected.mixin.net.minecraft.world.level.chunk.storage;

//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.world.level.chunk.storage.ChunkSerializer.class)
public abstract class ChunkSerializerMixin {
    @Redirect(method = "write(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/level/chunk/ChunkAccess;)Lnet/minecraft/nbt/CompoundTag;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/GenerationStep$Carving;values()[Lnet/minecraft/world/level/levelgen/GenerationStep$Carving;"))
    private static net.minecraft.world.level.levelgen.GenerationStep.Carving[] redirectGenerationStepCarving() {
        return CommonValues.GENERATION_STEP_CARVINGS;
    }
}
*///?}
