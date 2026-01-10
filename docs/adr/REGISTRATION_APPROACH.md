# Registration Approach & Descriptor Pattern

## Context
When registering blocks and items in a Minecraft mod, there is often a conflict between maintaining a clean Domain layer and satisfying the requirements of the Minecraft/Fabric engine (e.g., providing `BlockBehaviour.Properties`).

## Decision
We have implemented the **Descriptor Pattern**. This pattern decouples the "source of truth" (what a block *is*) from the "implementation details" (how Minecraft registers it).

### 1. Domain Descriptors
We define pure Kotlin data classes in the `domain` layer that capture the characteristics of our objects without any dependency on Minecraft classes.

- **`BlockDescriptor`**: Hardness, Resistance, Tool requirement, etc.
- **`ItemDescriptor`**: Max stack size, etc.

### 2. Enum-Based Registry
Our Domain enums (`WokBlock`, `WokItem`) now hold these descriptors instead of just a raw ID. This makes the domain the authoritative source for all characteristics of the mod's content.

### 3. Infrastructure Mapping
The Infrastructure layer (`FabricWokBlocksRegistry`, etc.) iterates through the domain enums and "translates" the descriptors into engine-specific objects like `BlockBehaviour.Properties`.

## Consequences

### Pros:
- **Portability**: Porting to NeoForge is straightforward because all logic/data is in the `domain`. Only the "translations" in the `infrastructure` need to be rewritten.
- **Granular Control**: We can set different hardness or stack sizes for each item within a centralized loop, avoiding "one-by-one" registration boilerplate.
- **Type Safety**: IDE autocompletion and compiler checks ensure that every registered object has the necessary metadata.

### Cons:
- **Abstraction Layer**: Adds one extra step (the descriptor class) compared to a standard, non-DDD mod. This is considered acceptable for the long-term maintainability and multi-platform goals of the project.
