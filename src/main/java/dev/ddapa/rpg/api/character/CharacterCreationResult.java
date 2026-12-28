package dev.ddapa.rpg.api.character;

/** Result of a server-side character creation request. */
public enum CharacterCreationResult {
    CREATED,
    ALREADY_EXISTS,
    INVALID_CLASS,
    INVALID_PLAYER
}
