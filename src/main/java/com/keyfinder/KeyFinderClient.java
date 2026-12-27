package com.keyfinder;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Initial project scaffold.
 *
 * The next implementation step is to add client-side inventory inspection
 * and rendering. A client mod can only inspect container contents that the
 * server has actually synchronized to the client; it cannot reveal hidden
 * contents of unopened server-side containers.
 */
public final class KeyFinderClient implements ClientModInitializer {
    public static final String MOD_ID = "reallyworld_keyfinder";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("ReallyWorld KeyFinder prototype loaded.");
    }
}
