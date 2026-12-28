# RPG API

Shared contracts for the modular Minecraft RPG server.

## Target
- Minecraft 1.18.2
- Minecraft Forge 40.3.12
- Java 17

## Purpose
This module defines stable interfaces shared by the RPG modules. It does not own
character progression, economy, quests, permissions, menus, or other gameplay logic.

## Initial contracts
- `RpgApi`: service entry point implemented by `rpg-core`.
- `PlayerCharacter`: read-only character view identified by Minecraft player UUID.
- `CharacterStats` and `AttributeType`: shared attribute model.

## Compatibility policy
Modules should depend on this API rather than directly on one another. Changes to
public interfaces must follow semantic versioning:
- PATCH: compatible fixes and documentation.
- MINOR: backward-compatible additions.
- MAJOR: breaking contract changes.

Persistent character data and gameplay rules belong to `rpg-core`, not this module.
