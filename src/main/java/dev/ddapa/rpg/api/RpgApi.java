package dev.ddapa.rpg.api;

import dev.ddapa.rpg.api.character.CharacterData;
import dev.ddapa.rpg.api.character.CharacterCreationResult;

import java.util.Optional;
import java.util.UUID;

/**
 * Public character service contract implemented by rpg-core.
 * Other gameplay modules must use this contract instead of core internals.
 */
public interface RpgApi {
    Optional<CharacterData> getCharacter(UUID playerId);

    CharacterCreationResult createCharacter(UUID playerId, String classId);
}
