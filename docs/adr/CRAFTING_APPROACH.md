# Crafting Recipes Approach

## The "Domain vs. Engine" Dilemma
In a standard Minecraft mod, recipes are usually **Data-Driven** (JSON files in `resources/data/.../recipes/`). This is purely infrastructure. 

However, since your project follows a **Domain-Centric** (DDD) architecture, you have a more elegant choice: **Define the recipe logic in the Domain and let the Infrastructure generate the JSONs.**

---

## 1. Domain-Centric Recipe Definition
Just like we did with `BlockDescriptor`, we should define an `ItemRecipe` in the domain. This keeps the *knowledge* of how to build a Wok inside your business logic, not just in a hidden JSON folder.

### Proposed Domain Model:
```kotlin
// In domain.recipes
data class RecipeDescriptor(
    val output: MinecraftId,
    val pattern: List<String>,
    val ingredients: Map<Char, RecipeIngredient>
)

sealed class RecipeIngredient {
    data class Vanilla(val id: String) : RecipeIngredient()
    data class Mod(val item: WokItem) : RecipeIngredient()
}

object WokRecipes {
    val WOK_RECIPE = RecipeDescriptor(
        output = MinecraftId("wok"),
        pattern = listOf(
            " C ",
            "W#W", // W=Chain, #=Cauldron, C=Campfire (conceptually)
            "   "
        ),
        ingredients = mapOf(
            '#' to RecipeIngredient.Vanilla("cauldron"),
            'C' to RecipeIngredient.Vanilla("campfire"),
            'W' to RecipeIngredient.Vanilla("chain")
        )
    )
}
```

---

## 2. Infrastructure Translation (Fabric Datagen)
Instead of writing the JSON by hand, you use **Fabric Data Generation**. Your Datagen class in the infrastructure layer will:
1.  Read the `WokRecipes.WOK_RECIPE` from the Domain.
2.  Translate it into Fabric's `RecipeExporter` calls.

### Why this is better:
- **Portability**: When you move to NeoForge, you don't touch the recipe definition. You only write a new "NeoForgeRecipeProvider" that reads the same Domain object.
- **Type Safety**: If you rename an item ID in your Domain, your recipe will break at compile-time (or during Datagen), not in a confusing way at runtime.
- **Single Source of Truth**: The "what" (Ingredients) is in the Domain; the "how" (JSON format) is in the Infrastructure.

---

## 3. Specific Recipe for the Wok
Based on your requirement: **1 Cauldron, 1 Campfire, 2 Chains**.

A common "Wok-like" shaped recipe would look like this in your domain:
```kotlin
val WOK = RecipeDescriptor(
    output = MinecraftId("wok"),
    pattern = listOf(
        " # ",  // Cauldron in the middle
        "C C",  // Chains on the sides
        " F "   // Campfire at the bottom? 
    ),
    ingredients = mapOf(
        '#' to RecipeIngredient.Vanilla("cauldron"),
        'C' to RecipeIngredient.Vanilla("chain"),
        'F' to RecipeIngredient.Vanilla("campfire")
    )
)
```

## Recommendation
**Do it in the Domain.**
Use a `RecipeDescriptor` pattern. It perfectly fits your current architecture, keeps your code platform-independent, and makes future ports to NeoForge effortless since you won't have to "re-discover" your JSON recipes—they are already in your code.

> [!TIP]
> This also allows you to easily add "Dynamic Recipes" later (e.g., custom logic for special Woks) that a static JSON couldn't handle easily.
