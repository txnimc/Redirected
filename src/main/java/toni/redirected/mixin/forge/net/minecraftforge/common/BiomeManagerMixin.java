package toni.redirected.mixin.forge.net.minecraftforge.common;

//? if !fabric && <1.21 {
/*import toni.redirected.forge.utils.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = net.minecraftforge.common.BiomeManager.class, remap = false)
public abstract class BiomeManagerMixin {
    @Redirect(method = "setupBiomes()[Lnet/minecraftforge/common/BiomeManager$TrackedList;", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/common/BiomeManager$BiomeType;values()[Lnet/minecraftforge/common/BiomeManager$BiomeType;"))
    private static net.minecraftforge.common.BiomeManager.BiomeType[] redirectBiomeManagerBiomeTypes() {
        return CommonValues.BIOME_TYPES;
    }
}
*///?}
