package toni.redirected.mixin.net.minecraft.client.gui.screens.inventory;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.inventory.StructureBlockEditScreen.class)
public abstract class StructureBlockEditScreenMixin {
    @Redirect(method = "init()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Mirror;values()[Lnet/minecraft/world/level/block/Mirror;"))
    private net.minecraft.world.level.block.Mirror[] redirectMirrors() {
        return CommonValues.MIRRORS;
    }
}
