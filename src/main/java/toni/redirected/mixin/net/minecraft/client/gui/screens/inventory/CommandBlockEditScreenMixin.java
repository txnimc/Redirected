package toni.redirected.mixin.net.minecraft.client.gui.screens.inventory;

//? if <26.1 {
/*import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen.class)
public abstract class CommandBlockEditScreenMixin {
    @Redirect(method = "init()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/CommandBlockEntity$Mode;values()[Lnet/minecraft/world/level/block/entity/CommandBlockEntity$Mode;"))
    private net.minecraft.world.level.block.entity.CommandBlockEntity.Mode[] redirectCommandBlockEntityModes() {
        return CommonValues.COMMAND_BLOCK_ENTITY_MODES;
    }
}
*///?}
