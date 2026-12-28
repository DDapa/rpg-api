package dev.ddapa.rpg.api.character;

/**
 * Stable identifiers for common RPG character attributes.
 * Gameplay modules may extend this model through their own APIs.
 */
public enum AttributeType {
    STRENGTH,
    DEXTERITY,
    INTELLIGENCE,
    VITALITY,
    DEFENSE,
    CRITICAL_CHANCE,
    CRITICAL_DAMAGE
}
