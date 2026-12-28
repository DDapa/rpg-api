package dev.ddapa.rpg.api;

import dev.ddapa.rpg.api.character.PlayerCharacter;

import java.util.Optional;
import java.util.UUID;

/**
 * Public service contract exposed by the RPG core module.
 * Implementations are provided by rpg-core, not by this API module.
 */
public interface RpgApi {
    Optional<PlayerCharacter> getCharacter(UUID playerId);
}
