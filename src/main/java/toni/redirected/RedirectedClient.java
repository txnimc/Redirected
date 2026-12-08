package toni.redirected;

/** Client-only setup, called by each loader's client entry after {@link Redirected#init}. Never runs on a dedicated server. */
public final class RedirectedClient {
    private RedirectedClient() {
    }

    public static void init() {
        Redirected.LOG.info("{} client ready", Redirected.NAME);
    }
}
