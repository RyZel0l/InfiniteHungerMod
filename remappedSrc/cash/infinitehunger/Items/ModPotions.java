package cash.infinitehunger.Items;

import cash.infinitehunger.infinitehunger;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public final class ModPotions {
	private ModPotions() {}
	public static final Potion EXAMPLE_POTION = register("example_potion", new Potion("example_potion", new StatusEffectInstance(StatusEffects.SPEED, 20 * 60, 0)));
	private static Potion register(String name, Potion potion) {
		RegistryKey<Potion> key = RegistryKey.of(RegistryKeys.POTION, infinitehunger.id(name));
		return Registry.register(Registries.POTION, key, potion);
	}
	public static void initialize() {
		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder ->
				builder.registerPotionRecipe(Potions.AWKWARD, Ingredient.ofItems(ModItems.CUSTOM_ITEM), Registries.POTION.getEntry(EXAMPLE_POTION)));
	}
}
