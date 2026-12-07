package toni.redirected.mixin.net.minecraft.client.tutorial;

//? if <26.1 {
/*import toni.redirected.utils.map.ClientMaps;
import net.minecraft.client.tutorial.TutorialSteps;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(TutorialSteps.class)
public abstract class TutorialStepsMixin {
    
    @Overwrite
    public static TutorialSteps getByName(String name) {
        return ClientMaps.TUTORIAL_STEPS_NAME_MAP.getOrDefault(name, TutorialSteps.NONE);
    }
}
*///?}
