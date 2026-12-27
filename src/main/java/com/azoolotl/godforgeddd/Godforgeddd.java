package com.azoolotl.godforgeddd;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Minimal entrypoint so the empty repository is a valid, buildable Fabric mod.
 * Replace or extend this class when the actual mod source is added.
 */
public final class Godforgeddd implements ModInitializer {
    public static final String MOD_ID = "godforgeddd";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Godforgeddd initialized.");
    }
}
