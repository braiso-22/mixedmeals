package mixedmeals.wok

import mixedmeals.domain.Dish
import mixedmeals.domain.DishType
import mixedmeals.domain.Ingredient
import mixedmeals.domain.IngredientTag
import mixedmeals.domain.effect.Amplifier
import mixedmeals.domain.effect.Duration
import mixedmeals.domain.effect.MagicEffect
import mixedmeals.ModContent
import net.minecraft.ChatFormatting
import net.minecraft.core.component.DataComponents
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier
import net.minecraft.sounds.SoundEvents
import net.minecraft.tags.TagKey
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.ItemUseAnimation
import net.minecraft.world.item.component.Consumable
import net.minecraft.world.item.component.ItemLore
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect

/**
 * Food categories from the common `c:` tags, which both Fabric API and NeoForge fill in (and other
 * mods add their foods to). Same ids as Fabric's `ConventionalItemTags` and NeoForge's `Tags.Items`.
 */
object FoodTags {
    private fun tag(path: String): TagKey<Item> = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", path))

    val BREAD_FOODS = tag("foods/bread")
    val RAW_MEAT_FOODS = tag("foods/raw_meat")
    val COOKED_MEAT_FOODS = tag("foods/cooked_meat")
    val VEGETABLE_FOODS = tag("foods/vegetable")
    val FRUIT_FOODS = tag("foods/fruit")
    val BERRY_FOODS = tag("foods/berry")
}

/**
 * Translates a Minecraft [ItemStack] into a domain [Ingredient], reading its food
 * stats, status effects (from potions and edible effects) and food category tags.
 */
object IngredientMapper {
    fun toIngredient(stack: ItemStack): Ingredient? {
        if (stack.isEmpty) return null
        val food = stack.get(DataComponents.FOOD)
        return Ingredient(
            id = BuiltInRegistries.ITEM.getKey(stack.item).toString(),
            nutrition = food?.nutrition() ?: 0,
            saturation = food?.saturation() ?: 0f,
            effects = extractEffects(stack),
            tags = extractTags(stack),
        )
    }

    private fun extractEffects(stack: ItemStack): List<MagicEffect> {
        val instances = mutableListOf<MobEffectInstance>()
        stack.get(DataComponents.POTION_CONTENTS)?.allEffects?.forEach { instances.add(it) }
        stack.get(DataComponents.CONSUMABLE)?.onConsumeEffects()
            ?.filterIsInstance<ApplyStatusEffectsConsumeEffect>()
            ?.forEach { instances.addAll(it.effects()) }
        return instances.mapNotNull { it.toMagicEffectOrNull() }
    }

    private fun extractTags(stack: ItemStack): List<IngredientTag> {
        val holder = stack.typeHolder()
        val tags = mutableListOf<IngredientTag>()
        if (stack.has(DataComponents.POTION_CONTENTS)) tags.add(IngredientTag.POTION)
        if (holder.`is`(FoodTags.BREAD_FOODS)) tags.add(IngredientTag.BREAD)
        if (holder.`is`(FoodTags.RAW_MEAT_FOODS) ||
            holder.`is`(FoodTags.COOKED_MEAT_FOODS)
        ) tags.add(IngredientTag.MEAT)
        if (holder.`is`(FoodTags.VEGETABLE_FOODS)) tags.add(IngredientTag.VEGETABLE)
        if (holder.`is`(FoodTags.FRUIT_FOODS) ||
            holder.`is`(FoodTags.BERRY_FOODS)
        ) tags.add(IngredientTag.FRUIT)
        return tags
    }

    private fun MobEffectInstance.toMagicEffectOrNull(): MagicEffect? {
        val id = this.effect.unwrapKey().map { it.identifier().toString() }.orElse(null) ?: return null
        return MagicEffect(
            effectId = id,
            duration = Duration(this.duration.coerceAtLeast(0)),
            // Minecraft amplifiers are 0-based (0 = level I); the domain requires a positive value.
            amplifier = Amplifier(this.amplifier + 1),
        )
    }
}

/** Builds the resulting dish [ItemStack] from a domain [Dish], carrying its computed stats. */
object DishItemFactory {
    fun itemFor(type: DishType): Item = when (type) {
        DishType.SANDWICH -> ModContent.SANDWICH
        DishType.STEW -> ModContent.STEW
        DishType.SALAD -> ModContent.SALAD
        DishType.FRUIT_SALAD -> ModContent.FRUIT_SALAD
        DishType.GARBAGE -> ModContent.GARBAGE
    }

    fun create(dish: Dish, lore: List<Component> = emptyList()): ItemStack {
        val stack = ItemStack(itemFor(dish.type))
        stack.set(DataComponents.FOOD, FoodProperties(dish.totalNutrition, dish.totalSaturation, false))
        if (lore.isNotEmpty()) stack.set(DataComponents.LORE, ItemLore(lore))
        dish.effect?.let { effect -> applyEffect(stack, effect) }
        return stack
    }

    /** Purple tooltip line describing the effect the dish grants, e.g. "Regeneration 2 (1:30)". */
    fun effectLore(effect: MagicEffect): Component? {
        val holder = BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(effect.effectId)).orElse(null) ?: return null
        val seconds = effect.duration.value / 20
        val time = "%d:%02d".format(seconds / 60, seconds % 60)
        val line = Component.empty().append(holder.value().displayName)
        if (effect.amplifier.value > 1) line.append(Component.literal(" ${effect.amplifier.value}"))
        line.append(Component.literal(" ($time)"))
        return line.withStyle(ChatFormatting.DARK_PURPLE)
    }

    private fun applyEffect(stack: ItemStack, effect: MagicEffect) {
        val holder = BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(effect.effectId)).orElse(null) ?: return
        // Give the dish the enchantment glint so effect-bearing meals stand out, like an enchanted item.
        stack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
        val instance = MobEffectInstance(
            holder,
            effect.duration.value,
            (effect.amplifier.value - 1).coerceAtLeast(0),
        )
        stack.set(
            DataComponents.CONSUMABLE,
            Consumable.builder()
                .consumeSeconds(1.6f)
                .animation(ItemUseAnimation.EAT)
                .sound(SoundEvents.GENERIC_EAT)
                .onConsume(ApplyStatusEffectsConsumeEffect(instance))
                .build(),
        )
    }
}
