package toni.redirected.mixin.net.minecraft.client.resources.sounds;

//? if <26.1 {
/*import toni.redirected.utils.map.ClientMaps;
import net.minecraft.client.resources.sounds.Sound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(Sound.Type.class)
public abstract class SoundTypeMixin {
    
    @Overwrite
    public static Sound.Type getByName(String name) {
        return ClientMaps.SOUND_TYPE_NAME_MAP.get(name);
    }
}
*///?}
