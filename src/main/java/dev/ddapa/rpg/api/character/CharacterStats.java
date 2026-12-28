package dev.ddapa.rpg.api.character;

import java.util.Map;

/**
 * Immutable view of a character's attributes.
 */
public interface CharacterStats {
    double get(AttributeType attribute);

    Map<AttributeType, Double> asMap();
}
