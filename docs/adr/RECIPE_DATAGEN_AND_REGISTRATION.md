# ADR: Recipe Datagen and Registration Approach Analysis

## Context
The project currently uses a **Descriptor-based Enum Registration** pattern. 
- Blocks are defined as an enum `WokBlock` holding a `BlockDescriptor`.
- Items are defined as an enum `WokItem` holding an `ItemDescriptor`.
- Infrastructure registries (`FabricWokBlocksRegistry`, etc.) iterate over these enums to perform Minecraft registration.

The user intends to have only one block (**the Wok**) for now and wants to evaluate if this abstraction is overkill and how it relates to recipe data generation.

## Analysis of Current State

### Recipe Data Generation
Currently, `FabricWokRecipiesProvider` implements `FabricRecipeProvider`. 
- It uses `registries.lookupOrThrow<Item>(Registries.ITEM)` to fetch items for recipes.
- Since the registered `Block` and `Item` instances are **private** within the registries, they cannot be directly referenced in the datagen code.
- Recipes must rely on `Identifier` lookups or manual references.

### Registration via Enum List
**Pros:**
- **Centralized**: Adding a new item is a single line in an enum.
- **Consistent**: All items follow the same registration logic.
- **Batched Datagen**: Can iterate over the enum to generate tags, models, or simple recipes automatically.

**Cons:**
- **Limited Flexibility**: Harder to use custom block classes (e.g., `WokBlock : Block`) without adding factory logic to the enum or registry.
- **Accessibility**: The actual Minecraft instances are hidden, making them harder to use in other parts of the code (like recipes).
- **Overhead**: For a single block, the abstraction of Enums -> Descriptors -> Registry Mapping adds multiple files and layers for little gain.

## Relationship to Block Registries

The registration approach directly impacts how recipes are defined:

1. **Enum-based**: 
   - Recipes are usually decoupled from the registration. 
   - Good if you have 100 items where each has a "smelting" recipe (you can loop the enum).
   - Poor if you have 10 unique items with complex crafting shapes, as you still have to write them manually but lose the benefit of direct constant access.

2. **Item-by-Item (Direct Constants)**:
   - Recipes can directly reference `MyBlocks.WOK`.
   - This provides better IDE support (Go to Definition, usage tracking).
   - Simplifies the Infrastructure layer.

## Recommendations

Given that only one block is planned:

1. **Switch to Direct Registration**: 
   - Move away from the Enum list for Blocks/Items.
   - Use top-level constants or an object (e.g., `WokBlocks`) to hold the registered instances.
   - This allows the `WokBlock` to have its own specialized class if needed for logic (like ticking or inventory management).

2. **Expose Registered Instances**:
   - Ensure that whatever is registered is available as a public constant.
   - This will simplify `FabricWokRecipiesProvider` as it can use the constants directly instead of registry lookups.

3. **Keep Descriptors (Optional)**:
   - If DDD purity is important, the `BlockDescriptor` can still be used to initialize the block properties, but the registration itself should be explicit.

## Conclusion
For a mod with a narrow scope (1 block, few items), the **Item-by-Item** registration is superior as it reduces cognitive load, simplifies the infrastructure, and provides better developer experience for datagen and logic implementation.
