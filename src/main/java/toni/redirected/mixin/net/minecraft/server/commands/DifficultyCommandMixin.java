package toni.redirected.mixin.net.minecraft.server.commands;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.server.commands.DifficultyCommand.class)
public abstract class DifficultyCommandMixin {
    @Redirect(method = "register(Lcom/mojang/brigadier/CommandDispatcher;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/Difficulty;values()[Lnet/minecraft/world/Difficulty;"))
    private static net.minecraft.world.Difficulty[] redirectDifficulties() {
        return CommonValues.DIFFICULTIES;
    }
}
