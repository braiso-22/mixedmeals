# Project Analysis Update (January 2026)

## Current State of the Codebase

### 1. Refactored Registration & Domain
The project has successfully moved away from an enum-based registration to an **Object-based Approach**.
- **Domain**: `WokBlocks` and `WokItems` are now singletons holding lists of `BlockDescriptor` and `ItemDescriptor`. This allows for a more flexible definition of content while keeping the domain "pure" from Minecraft dependencies.
- **Infrastructure**: `FabricWokBlocksRegistry` and `FabricWokItemsRegistry` now explicitly register items and expose them as public constants. This significantly simplifies access for Datagen and other infrastructure components.

### 2. Localization (Translations)
- **Framework-Specific Datagen**: We have implemented `FabricWokEnglishProvider` and `FabricWokSpanishProvider`. 
- **Automated Lang Files**: The project uses Data Generation to produce `en_us.json` and `es_es.json`.
- **Architectural Decision**: We decided to keep specific translations in the Infrastructure layer to allow framework-specific mapping, as discussed in the ADRs.

### 3. Cooking Logic (The Wok)
- **Domain Purity**: The `Wok` domain object handles the core logic of combining ingredients, calculating nutrition, and determining dish types.
- **Dynamic Dishes**: The system supports calculating nutrition/saturation sums and magic effect duration/amplifiers.

### 4. Recent Improvements
- **Explicit Constants**: Moving to `FabricWokItemsRegistry.SANDWICH` instead of registry lookups has made the code more readable and IDE-friendly.
- **Recipe Simplification**: The `FabricWokRecipiesProvider` now uses direct references, making it easier to define complex recipes like the Wok itself (using Cauldron + Chains + Campfire).

## Strategic Roadmap & Next Steps

### Dynamic Food Values (Priority)
- **Implementation**: We will implement the bridge between the domain `Dish` (which already has nutrition stats) and the Minecraft `ItemStack` using **Data Components**.
- **The Wok Block**: We need to implement the actual `BlockEntity` and `Container` logic to bridge the domain `Wok` logic with the world.

### Persistence & NBT
- We need to ensure that the custom stats on dishes are persisted when saved to the world/inventory (Data Components handle this automatically in 1.21.1).

### GUI & User Interaction
- Implementation of a custom UI for the Wok, likely following the "Clean Architecture" pattern where the UI sends commands to the application layer.

## Conclusion
The project is in a high-quality state. The separation of concerns is exceptional for a Minecraft mod, making it resilient to framework changes and easy to test. The recent refactoring has "unlocked" easier development in the infrastructure layer.
