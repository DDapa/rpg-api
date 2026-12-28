package dev.ddapa.rpg.api.character;

import java.util.Objects;
import java.util.UUID;

/** Immutable public snapshot of a player's persisted RPG character. */
public final class CharacterData {
    private final UUID playerId;
    private final String classId;
    private final String className;
    private final long createdAt;

    public CharacterData(UUID playerId, String classId, String className, long createdAt) {
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.classId = Objects.requireNonNull(classId, "classId");
        this.className = Objects.requireNonNull(className, "className");
        this.createdAt = createdAt;
    }

    public UUID getPlayerId() { return playerId; }
    public String getClassId() { return classId; }
    public String getClassName() { return className; }
    public long getCreatedAt() { return createdAt; }
}
