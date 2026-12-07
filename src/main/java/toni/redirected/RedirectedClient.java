package toni.redirected;

import toni.redirected.platform.Platform;
import toni.redirected.playtest.PlaytestChecks;

/** Client-only setup, called by each loader's client entry after {@link Redirected#init}. Never runs on a dedicated server. */
public final class RedirectedClient {
    private RedirectedClient() {
    }

    public static void init() {
        // Checks a playtest script can run with `java <name>` (dev/playtest/README.md). Registering is free; they only
        // run during a playtest. Add one for each feature you want checked from inside the game.
        PlaytestChecks.register("mod_loaded", () -> PlaytestChecks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        PlaytestChecks.register("redirected_audit", () -> {
            java.util.List<String> failures = new java.util.ArrayList<>();
            String summary = toni.redirected.selftest.MixinAudit.run(failures);
            failures.forEach(f -> Redirected.LOG.error("[audit] {}", f));
            return PlaytestChecks.result(failures.isEmpty(), summary + (failures.isEmpty() ? "" : ": " + failures.get(0)));
        });
        Redirected.LOG.info("{} client ready", Redirected.NAME);
    }
}
