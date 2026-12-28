package dev.ddapa.rpg.api.character;

import java.util.UUID;

/**
 * Read-only public view of an RPG character.
 * UUID is the stable player identity; never use the Minecraft player name as a key.
 */
public interface PlayerCharacter {
    UUID getPlayerId();

    int getLevel();

    long getExperience();

    CharacterStats getStats();
}
