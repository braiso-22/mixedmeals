# Mixed Meals

🌐 **English** · [Español](README.es.md)

**Cook vanilla food and potions together in a Wok to craft custom, stackable meals — and combine potion effects so their durations add up.**

Ever wished your Night Vision lasted **1 hour instead of 3 minutes**? Mixed Meals lets you throw several Night Vision potions (plus a bit of food) into a Wok and walk away with a single, stackable meal that grants Night Vision for the *combined* duration. No more juggling a stack of short potions.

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

![Cooking bread, carrots and steak in the Wok](docs/media/1-cocinar.gif)

### 4. Eat well

Take your dish. If you cook the same recipe again, identical meals **stack together** in the output.

---

## The star feature: combining effect durations

When you cook potions together, **their durations add up** into a single meal.

**Example — long-lasting Night Vision:**
1. Put **1 food item** (e.g. bread, a carrot, steak…) in the grid. *(You need at least one real food — potions alone become Garbage.)*
2. Add several **Night Vision** potions.
3. Cook.

![Six Night Vision potions and a bread cooked into one 48-minute meal](docs/media/2-sumar-efectos.gif)

The resulting meal grants **Night Vision for the sum of every potion's duration**. Eight 8-minute potions → roughly an hour of Night Vision in a single, stackable bite — and you get 8 empty bottles back.

![Eating the meal at night gives Night Vision](docs/media/3-comer.gif)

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

A dish's **nutrition and saturation** are the sum of all its ingredients, so heartier ingredients make more filling meals. Food categories use the common `c:` tags shared by Fabric and NeoForge, so modded foods that are tagged correctly work too.

---

## Requirements

Minecraft **26.1** to **26.4**, with either loader:

- **Fabric**: [Fabric Loader](https://fabricmc.net/) 0.20.1+, [Fabric API](https://modrinth.com/mod/fabric-api) and [Fabric Language Kotlin](https://modrinth.com/mod/fabric-language-kotlin).
- **NeoForge**: [NeoForge](https://neoforged.net/) and [Kotlin for Forge](https://modrinth.com/mod/kotlin-for-forge).

## Installation

1. Install Fabric Loader or NeoForge for your Minecraft version.
2. Drop **Mixed Meals** and its requirements above into your `mods/` folder.
3. Launch the game.

---

## Development

Written in Kotlin, from the template
[minecraft-mod-template](https://github.com/braiso-22/minecraft-mod-template). Built with
[Stonecutter](https://stonecutter.kikugie.dev/): one `src/` for every Minecraft version and
loader, with `versions/{minecraft}-{loader}` subprojects. Needs JDK 25 (Gradle downloads it
if missing).

| Minecraft | Fabric | NeoForge |
|---|---|---|
| 26.1 | yes | yes |
| 26.2 | yes | yes |
| 26.3 | yes | yes |
| 26.4 | yes | yes |

```sh
./gradlew build                          # every version and loader
./gradlew :26.3-fabric:test              # unit tests (Fabric only)
./gradlew :26.3-fabric:runGameTest       # end-to-end game tests in a server (Fabric only)
./gradlew :26.3-fabric:runDatagen        # recipes and translations into src/generated/26.3/
./gradlew :26.3-fabric:runClient         # play in dev (also :26.3-neoforge:runClient, ...)
./gradlew buildAndCollect                # jars into build/libs/<mod version>/
./gradlew "Set active project to 26.3-neoforge"   # switch the code the IDE sees
./gradlew "Reset active project"         # run before committing
scripts/sync-template.sh                 # bring the template's shared files into this mod
```

Versions of Minecraft, loaders and dependencies live in `stonecutter.properties.toml`.

- The cooking rules live in the **domain** (`src/main/kotlin/mixedmeals/domain/`): plain Kotlin
  with no Minecraft, covered by unit tests. Start there to understand or change how dishes and
  effects are resolved.
- The Minecraft side (block, block entity, menu, screen, dish items) lives in
  `src/main/kotlin/mixedmeals/wok/`; registration in `ModContent`, called by each loader.

**PRs are open and very welcome!** Whether it's a bug fix, a new dish, better textures,
translations, or a balance tweak. If you're unsure about an idea, open an issue first.

### Releasing

Pushing to `main` builds and tests the mod. When `mod.version` in
`stonecutter.properties.toml` has no `v<version>` tag yet and `publish.modrinth_id` is set, the
[release workflow](.github/workflows/build.yml) publishes the Fabric and NeoForge jars to
Modrinth, updates the Modrinth description from this README (everything above «Development») and
creates the tag and a GitHub release. So, to release:

1. Add a `## <version>` section at the top of [CHANGELOG.md](CHANGELOG.md).
2. Bump `mod.version`.
3. Push to `main`.

## Docs

- [Idea](docs/idea.md) (in Spanish).
- [Requirements](docs/requisitos/README.md) (in Spanish), one file per topic.

## License

CC0-1.0 — see [LICENSE](LICENSE).
