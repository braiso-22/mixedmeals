# MixedMeals Project Analysis

## Overview
**MixedMeals** is a Minecraft Fabric mod (targeted at version 1.21.1) built with Kotlin. The mod's core loop revolves around a specialized cooking mechanic—the **Wok**—which allows players to combine vanilla food items with potions.

The goal is to create "Dishes" that:
- Inherit nutrition and saturation from ingredients.
- Gain potion effects.
- Remain stackable (unlike vanilla stews/soups).

## Architecture & Design Patterns
The project's most defining "quirk" is its strict adherence to **Clean Architecture / Domain-Driven Design (DDD)** principles, which is uncommon in the Minecraft modding scene.

### Layered Structure:
- **`domain`**: Contains the "pure" logic. It defines what a `Wok`, `Dish`, or `Ingredient` is without knowing about Minecraft's internal `ItemStack` or `Level` classes directly.
- **`application`**: Defines the "Ports" (interfaces) for how the mod interacts with the world (e.g., `WokBlocksRegistry`).
- **`infrastructure`**: The "Adapters". This layer bridges the domain to Minecraft/Fabric APIs, handling block/item registration and event hooks.

## Key Mechanics & Logic
The cooking logic is encapsulated in `Wok.kt` and follows specific rules:

1.  **Effect Combining**: 
    - You can only have **one unique effect type** per dish. 
    - Mixing different effects (e.g., Strength + Speed) results in a "Garbage" item.
2.  **Amplifier Calculation**: 
    - If multiple potions of the same type are added, the resulting amplifier is `min + max` of the ingredients. This creates a strategic incentive for high-tier cooking.
3.  **Dish Classification**:
    - The resulting dish type is dynamically determined by ingredients:
        - Contains Bread -> **Sandwich**
        - Contains Meat -> **Stew**
        - Contains Vegetables -> **Salad**
        - Contains Fruit -> **Fruit Salad**
4.  **Secondary Outputs**: 
    - Cooking with potions returns empty glass bottles to the output, mimicking realistic behavior.

## Quirks & Observations

- **Kotlin-Centric**: The project uses Kotlin features like `EnumEntries`, `data class` validation (`require`), and functional collection processing throughout.
- **Enum-Driven Content**: Blocks and items are defined as Enums in the domain (`WokBlock`, `WokItem`). This makes the content "discoverable" by logic while keeping registration centralized in the infrastructure layer.
- **Data-Driven**: Heavy reliance on Fabric's Data Generation for assets, ensuring consistency between code and JSON definitions.
- **Custom Wrapper Types**: Uses custom value objects like `MinecraftId`, `Amplifier`, and `Duration` to maintain type safety and domain purity.

## Testing & Quality
The project demonstrates a strong commitment to correctness through automated testing:
- **Domain Testing**: Extensive unit tests (e.g., `TestWok.kt`, `TestMagicEffect.kt`) validate the cooking logic, effect combinations, and dish classification independently of the Minecraft environment.
- **JUnit Integration**: Uses JUnit 5 for testing Kotlin code, which is integrated into the Gradle build process.

The project has a very solid foundation. The domain model for cooking is robust and well-tested (implied by the structure). Basic blocks and items are registered. The current focus appears to be on the bridge between this clean domain and the actual gameplay interaction (GUIs, Containers, etc.).
