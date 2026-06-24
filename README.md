# MixedMeals

🌐 **English** · [Español](README.es.md)

**Cook vanilla food and potions together in a Wok to craft custom, stackable meals — and combine potion effects so their durations add up.**

Ever wished your Night Vision lasted **1 hour instead of 3 minutes**? MixedMeals lets you throw several Night Vision potions (plus a bit of food) into a Wok and walk away with a single, stackable meal that grants Night Vision for the *combined* duration. No more juggling a stack of short potions.

---

## What it does

- 🍳 Adds a **Wok** block: a small cooking station with a 3×3 ingredient grid.
- 🥘 Turns ordinary food + potions into **5 custom dishes**: Sandwich, Stew, Salad, Fruit Salad, and Garbage.
- ⏫ **Stacks effect durations**: combine potions of the same effect and the resulting meal lasts as long as all of them put together.
- 📦 Dishes are **stackable** items (unlike potions), so you can carry many at once.
- 🍾 Hands back your **empty glass bottles** for every potion you cook.
- ✨ Meals that carry an effect get the **enchantment glint**, and their tooltip lists the effect and the ingredients used.

---

## Getting started

### 1. Craft the Wok

|       |          |       |
|:-----:|:--------:|:-----:|
|       | Cauldron |       |
| Iron Chain |     | Iron Chain |
|       | Campfire |       |

> A **Soul Campfire** works too instead of a regular Campfire.

### 2. Add ingredients

Right-click the placed Wok to open it. The 3×3 grid only accepts **food or potions** — up to 9 ingredients (one item per slot).

### 3. Wait for it to cook

The arrow fills up over ~10 seconds. When it finishes, the meal appears in the output slot, and any empty bottles appear in the second output slot.

### 4. Eat well

Take your dish. If you cook the same recipe again, identical meals **stack together** in the output.

---

## The star feature: combining effect durations

When you cook potions together, **their durations add up** into a single meal.

**Example — long-lasting Night Vision:**
1. Put **1 food item** (e.g. bread, a carrot, steak…) in the grid. *(You need at least one real food — potions alone become Garbage.)*
2. Add several **Night Vision** potions.
3. Cook.

The resulting meal grants **Night Vision for the sum of every potion's duration**. Eight 8-minute potions → roughly an hour of Night Vision in a single, stackable bite — and you get 8 empty bottles back.

> ⚠️ All effects must be the **same type**. Mixing, say, Night Vision + Strength produces **Garbage**. Cook one effect at a time.

Combining multiple potions also tends to **increase the effect level** (it blends the weakest and strongest amplifiers), so stacked potions can come out stronger as well as longer.

---

## Which dish do I get?

The dish type is decided by the food you put in (the first match wins):

| If your ingredients include… | You get a… |
|------------------------------|------------|
| Bread                        | **Sandwich** |
| Meat (and no bread)          | **Stew** |
| Vegetables (and none above)  | **Salad** |
| Fruit (and none above)       | **Fruit Salad** |
| None of the above            | **Stew** |

**Garbage** is produced when the mix doesn't make sense:
- You combined **different** potion effects, or
- You used **only potions** with no real food.

A dish's **nutrition and saturation** are the sum of all its ingredients, so heartier ingredients make more filling meals. Food categories use the standard Fabric common tags, so modded foods that are tagged correctly work too.

---

## Requirements

- Minecraft **26.2**
- [Fabric Loader](https://fabricmc.net/) **0.19.3+**
- [Fabric API](https://modrinth.com/mod/fabric-api)
- [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin)

## Installation

1. Install Fabric Loader for Minecraft 26.2.
2. Drop **MixedMeals**, **Fabric API** and **Fabric Language Kotlin** into your `mods/` folder.
3. Launch the game.

---

## Building from source

```bash
./gradlew build
```

The built jar lands in `build/libs/`. The project targets Java 25 (required by Minecraft 26.2); Gradle will provision a matching toolchain. To launch a dev client:

```bash
./gradlew runClient
```

---

## For developers — contributions welcome 🤝

**PRs are open and very welcome!** Whether it's a bug fix, a new dish, better textures, translations, or a balance tweak — feel free to open a Pull Request.

A few pointers to get going:

- The cooking rules live in the **domain layer** (`src/main/kotlin/.../domain/`) and are plain, framework-free Kotlin with unit tests — start there to understand or change how dishes and effects are resolved.
- The Minecraft glue (block, block entity, menu, item factory) lives under `src/main/kotlin/.../fabric/`.
- Run the tests with `./gradlew test`, and try changes in-game with `./gradlew runClient`.
- Design decisions are documented as ADRs in [`docs/adr/`](docs/adr).

If you're unsure about an idea, open an issue first and let's talk it through. New ingredient tags, dish types, and effect-combining rules are all fair game.

---

## License

CC0-1.0 — see [LICENSE](LICENSE).
