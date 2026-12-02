package cash.infinitehunger.Items;

import cash.infinitehunger.infinitehunger;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.BowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.world.item.*;
import java.util.function.Function;

public final class ModItems {
	private ModItems() {}
	private static Item register(String name, Function<Item.Settings, Item> factory, Item.Settings properties) {
		return Registry.register(Registries.ITEM, infinitehunger.id(name), factory.apply(properties));
	}

	public static final Item CUSTOM_ITEM = register("custom_item", Item::new, new Item.Settings());
	public static final Item CUSTOM_COAL = register("custom_coal", Item::new, new Item.Settings());

	private static final ToolMaterial EXAMPLE_MATERIAL = new ToolMaterial() {
		@Override public int getDurability() { return 500; }
		@Override public float getMiningSpeedMultiplier() { return 6.0F; }
		@Override public float getAttackDamage() { return 2.0F; }
		@Override public net.minecraft.registry.tag.TagKey<Block> getInverseTag() { return BlockTags.INCORRECT_FOR_IRON_TOOL; }
		@Override public int getEnchantability() { return 18; }
		@Override public Ingredient getRepairIngredient() { return Ingredient.ofItems(CUSTOM_ITEM); }
	};
	public static final Item EXAMPLE_SWORD = register("example_sword",
			p -> new SwordItem(EXAMPLE_MATERIAL, p), new Item.Settings());
	public static final Item EXAMPLE_SPEAR = register("example_spear",
			p -> new SwordItem(EXAMPLE_MATERIAL, p), new Item.Settings());
	public static final Item EXAMPLE_SHOVEL = register("example_shovel",
			p -> new ShovelItem(EXAMPLE_MATERIAL, p), new Item.Settings());
	public static final Item EXAMPLE_BOW = register("example_bow", BowItem::new,
			new Item.Settings().maxDamage(384));

	public static void initialize() {
		FuelRegistry.INSTANCE.add(CUSTOM_COAL, 1600);
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
			entries.add(CUSTOM_ITEM);
			entries.add(CUSTOM_COAL);
		});
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
			entries.add(EXAMPLE_SWORD);
			entries.add(EXAMPLE_SPEAR);
			entries.add(EXAMPLE_BOW);
		});
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> entries.add(EXAMPLE_SHOVEL));
	}
}
