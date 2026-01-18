# ADR: Mapping Naming Conventions (Official Mojang Mappings)

## Context
In many Fabric modding tutorials and documentation, terms like `ScreenHandler` and `HandledScreen` (from Yarn/Intermediary mappings) are commonly used to describe GUI logic. However, this project uses **Official Mojang Mappings**.

## Decision
We will use Mojang's naming conventions for all GUI and container-related classes:
*   Use `AbstractContainerMenu` instead of `ScreenHandler`.
*   Use `AbstractContainerScreen` instead of `HandledScreen` or `Screen` (for containers).
*   Use `MenuType` instead of `ScreenHandlerType`.

## Rationale
Using official mappings provides several benefits:
1.  **Direct Alignment**: The code directly matches the internal names used by Mojang, reducing confusion when reading Minecraft source code.
2.  **Consistency**: Ensures that all parts of the mod use the same naming scheme as the underlying platform when configured with official mappings.
3.  **Modern Standards**: Recent Minecraft versions and build systems (like NeoForge and modern Fabric configurations) increasingly favor official mappings.

## Consequences
Developers coming from Yarn-based environments should be aware of these naming differences. All new GUI components must adhere to the `AbstractContainerMenu` and `AbstractContainerScreen` hierarchy.
