package dev.ddapa.rpg.api;

import dev.ddapa.rpg.api.auth.AuthenticationService;

import java.util.Optional;

/** Runtime service registry shared by the independent RPG Forge mods. */
public final class RpgServices {
    private static volatile RpgApi characterApi;
    private static volatile AuthenticationService authenticationService;

    private RpgServices() {}

    public static void registerCharacterApi(RpgApi service) {
        if (service == null) throw new IllegalArgumentException("Character API cannot be null");
        characterApi = service;
    }

    public static Optional<RpgApi> getCharacterApi() {
        return Optional.ofNullable(characterApi);
    }

    public static void registerAuthenticationService(AuthenticationService service) {
        if (service == null) throw new IllegalArgumentException("Authentication service cannot be null");
        authenticationService = service;
    }

    public static Optional<AuthenticationService> getAuthenticationService() {
        return Optional.ofNullable(authenticationService);
    }
}
