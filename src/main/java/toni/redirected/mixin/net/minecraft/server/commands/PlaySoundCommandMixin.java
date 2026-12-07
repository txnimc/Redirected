package toni.redirected.mixin.net.minecraft.server.commands;

import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.server.commands.PlaySoundCommand.class)
public abstract class PlaySoundCommandMixin {
    @Redirect(method = "register(Lcom/mojang/brigadier/CommandDispatcher;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/sounds/SoundSource;values()[Lnet/minecraft/sounds/SoundSource;"))
    private static net.minecraft.sounds.SoundSource[] redirectSoundSources() {
        return CommonValues.SOUND_SOURCES;
    }
}
