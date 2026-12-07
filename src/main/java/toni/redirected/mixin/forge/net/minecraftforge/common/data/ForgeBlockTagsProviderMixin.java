package toni.redirected.mixin.forge.net.minecraftforge.common.data;

//? if !fabric && >=1.21 <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = net.neoforged.neoforge.common.data.internal.NeoForgeBlockTagsProvider.class, remap = false)
public abstract class ForgeBlockTagsProviderMixin {
    @Redirect(method = "addColored(Lnet/minecraft/tags/TagKey;Ljava/lang/String;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/DyeColor;values()[Lnet/minecraft/world/item/DyeColor;"))
    private net.minecraft.world.item.DyeColor[] redirectDyeColors() {
        return CommonValues.DYE_COLORS;
    }
}
*///?}
//? if !fabric && <1.21 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = net.minecraftforge.common.data.ForgeBlockTagsProvider.class, remap = false)
public abstract class ForgeBlockTagsProviderMixin {
    @Redirect(method = "addColored(Ljava/util/function/Consumer;Lnet/minecraft/tags/TagKey;Ljava/lang/String;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/DyeColor;values()[Lnet/minecraft/world/item/DyeColor;"))
    private net.minecraft.world.item.DyeColor[] redirectDyeColors() {
        return CommonValues.DYE_COLORS;
    }
}
*///?}
