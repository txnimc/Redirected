package toni.redirected.mixin.net.minecraft.client;

//? if (fabric) || (!fabric && >=26.1) {
import toni.redirected.utils.values.ClientValues;
import toni.redirected.utils.values.CommonValues;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(net.minecraft.client.Options.class)
public abstract class OptionsMixin {
    @Redirect(method = "processOptions(Lnet/minecraft/client/Options$FieldAccess;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/sounds/SoundSource;values()[Lnet/minecraft/sounds/SoundSource;"))
    private net.minecraft.sounds.SoundSource[] redirectSoundSources() {
        return CommonValues.SOUND_SOURCES;
    }

    @Redirect(method = "processOptions(Lnet/minecraft/client/Options$FieldAccess;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/PlayerModelPart;values()[Lnet/minecraft/world/entity/player/PlayerModelPart;"))
    private net.minecraft.world.entity.player.PlayerModelPart[] redirectPlayerModelParts() {
        return ClientValues.PLAYER_MODEL_PARTS;
    }
}
//?}
