package dev.ddapa.rpg.api;

import net.minecraftforge.fml.common.Mod;

/**
 * Entry point for the shared RPG API mod.
 */
@Mod(RpgApiMod.MOD_ID)
public final class RpgApiMod {
    public static final String MOD_ID = "rpg_api";

    public RpgApiMod() {
        // The API module intentionally contains contracts, not gameplay logic.
    }
}
