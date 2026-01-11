# Design: Dynamic Food Values (ADR)

## Context
In Minecraft, `Item` instances are singletons. By default, if an item is food, its nutritional values (nutrition and saturation) are fixed at registration.
The **MixedMeals** mod requires that dishes (Sandwiches, Stews, etc.) have dynamic values based on their ingredients. For example, a sandwich with "expensive" ingredients should heal more than a simple one.

## Proposed Solution
We will leverage Minecraft 1.20.5+ **Data Components** (specifically `DataComponentTypes.FOOD`) to override the base nutritional values of an `ItemStack` at runtime.

### 1. Domain Layer (Current State)
The `Dish` domain object already calculates and stores:
- `totalNutrition: Int`
- `totalSaturation: Float`

This is the "Source of Truth" calculated in `Wok.resolveDish()`.

### 2. Infrastructure Layer (Implementation)
When the mod creates a Minecraft `ItemStack` from a domain `Dish`, it must:
1. Identify the base `Item` (e.g., `FabricWokItemsRegistry.SANDWICH`).
2. Create the `ItemStack`.
3. Use the `ItemStack.set(DataComponentTypes.FOOD, ...)` method to apply a custom `FoodComponent`.

#### Pseudo-code for conversion:
```kotlin
fun Dish.toStack(): ItemStack {
    val item = when(this.type) {
        DishType.SANDWICH -> FabricWokItemsRegistry.SANDWICH
        DishType.STEW -> FabricWokItemsRegistry.STEW
        // ...
    }
    val stack = ItemStack(item)
    
    val foodComponent = FoodComponent.Builder()
        .nutrition(this.totalNutrition)
        .saturationModifier(this.totalSaturation)
        .build()
        
    stack.set(DataComponentTypes.FOOD, foodComponent)
    
    // Also apply effects if present
    this.effect?.let { 
        // Logic to apply PotionContents component
    }
    
    return stack
}
```

## Benefits
- **Per-instance values**: Each sandwich can have unique stats.
- **Stackability**: Minecraft handles stacking of items with different components correctly (they won't stack if stats differ, which is desired for distinct dishes).
- **Clean Architecture**: The domain remains pure, and the infrastructure handles the "Translation" to Minecraft-specific components.

## Drawbacks / Considerations
- **Component Complexity**: We must ensure all relevant components (food, effects, custom names) are synced correctly.
- **Recipe Conflicts**: Since these are dynamic, we can't use standard JSON recipes for the final dishes; the `Wok` block must handle the creation logic.
