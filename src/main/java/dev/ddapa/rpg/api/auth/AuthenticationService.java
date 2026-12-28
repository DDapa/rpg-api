package dev.ddapa.rpg.api.auth;

import java.util.UUID;

/** Authentication status exposed by rpg-auth to the other RPG modules. */
public interface AuthenticationService {
    boolean isAuthenticated(UUID playerId);
}
