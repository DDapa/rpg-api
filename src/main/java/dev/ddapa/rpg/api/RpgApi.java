package dev.ddapa.rpg.api;

import dev.ddapa.rpg.api.character.CharacterData;
import dev.ddapa.rpg.api.character.CharacterCreationResult;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

/**
 * Public server-side character service implemented by rpg-core.
 * Callers pass the authenticated server player; identity always comes from
 * the server-side Minecraft profile, never from client-provided UUID data.
 */
public interface RpgApi {
    Optional<CharacterData> getCharacter(ServerPlayer player);

    CharacterCreationResult createCharacter(ServerPlayer player, String classId);
}
