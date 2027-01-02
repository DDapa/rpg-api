package dev.ddapa.rpg.api;

import dev.ddapa.rpg.api.character.CharacterData;
import dev.ddapa.rpg.api.character.CharacterCreationResult;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

/** Public server-side character and progression service implemented by rpg-core. */
public interface RpgApi {
    Optional<CharacterData> getCharacter(ServerPlayer player);
    CharacterCreationResult createCharacter(ServerPlayer player, String classId);

    /** Adds RPG experience, never vanilla Minecraft experience. */
    boolean addExperience(ServerPlayer player, long amount);
}
