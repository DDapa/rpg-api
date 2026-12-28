package dev.ddapa.rpg.api.event;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.Event;

import java.util.Objects;

/** Fired by rpg-auth after a player has successfully authenticated. */
public final class PlayerAuthenticatedEvent extends Event {
    private final ServerPlayer player;

    public PlayerAuthenticatedEvent(ServerPlayer player) {
        this.player = Objects.requireNonNull(player, "player");
    }

    public ServerPlayer getPlayer() {
        return player;
    }
}
