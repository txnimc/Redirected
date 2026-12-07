package toni.redirected.platform.fabric;

//? fabric {
import toni.redirected.RedirectedClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RedirectedClient.init();
    }
}
//?}
