package dev.ddapa.rpg.api.character;

import java.util.Objects;
import java.util.UUID;

/** Immutable public snapshot of a player's persisted RPG character. */
public final class CharacterData {
    private final UUID playerId;
    private final String classId;
    private final String className;
    private final long createdAt;
    private final int level;
    private final long experience;
    private final long experienceToNextLevel;

    public CharacterData(UUID playerId, String classId, String className, long createdAt,
                         int level, long experience, long experienceToNextLevel) {
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.classId = Objects.requireNonNull(classId, "classId");
        this.className = Objects.requireNonNull(className, "className");
        this.createdAt = createdAt;
        this.level = Math.max(1, level);
        this.experience = Math.max(0L, experience);
        this.experienceToNextLevel = Math.max(1L, experienceToNextLevel);
    }

    public UUID getPlayerId() { return playerId; }
    public String getClassId() { return classId; }
    public String getClassName() { return className; }
    public long getCreatedAt() { return createdAt; }
    public int getLevel() { return level; }
    public long getExperience() { return experience; }
    public long getExperienceToNextLevel() { return experienceToNextLevel; }
    public float getExperienceProgress() {
        return Math.min(1.0F, (float) experience / (float) experienceToNextLevel);
    }
}
