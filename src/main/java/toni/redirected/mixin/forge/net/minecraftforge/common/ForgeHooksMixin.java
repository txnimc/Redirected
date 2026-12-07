package toni.redirected.mixin.forge.net.minecraftforge.common;

//? if !fabric && <1.21 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = net.minecraftforge.common.ForgeHooks.class, remap = false)
public abstract class ForgeHooksMixin {
    @Redirect(method = "readTypedPackFormats(Lcom/google/gson/JsonObject;)Ljava/util/Map;", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/packs/PackType;values()[Lnet/minecraft/server/packs/PackType;"))
    private static net.minecraft.server.packs.PackType[] redirectPackTypes() {
        return CommonValues.PACK_TYPES;
    }
}
*///?}
