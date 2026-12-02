package cash.infinitehunger;

import cash.infinitehunger.Items.ModBlocks;
import cash.infinitehunger.Items.ModItems;
import cash.infinitehunger.Items.ModPotions;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class infinitehunger implements ModInitializer {
	public static final String MOD_ID = "infinitehunger";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static final RegistryKey<ItemGroup> EXAMPLE_TAB_KEY = RegistryKey.of(RegistryKeys.ITEM_GROUP, id("examples"));

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModItems.initialize();
		ModBlocks.initialize();
		ModPotions.initialize();
		Registry.register(Registries.ITEM_GROUP, EXAMPLE_TAB_KEY, FabricItemGroup.builder()
				.displayName(Text.translatable("itemGroup.infinitehunger.examples"))
				.icon(() -> new ItemStack(ModItems.CUSTOM_ITEM))
				.build());
		ItemGroupEvents.modifyEntriesEvent(EXAMPLE_TAB_KEY).register(entries -> {
			entries.add(ModItems.CUSTOM_COAL);
			entries.add(ModItems.CUSTOM_ITEM);
			entries.add(ModItems.EXAMPLE_SWORD);
			entries.add(ModItems.EXAMPLE_SPEAR);
			entries.add(ModItems.EXAMPLE_SHOVEL);
			entries.add(ModItems.EXAMPLE_BOW);
			entries.add(ModBlocks.EXAMPLE_BLOCK);
			ItemStack potionStack = new ItemStack(net.minecraft.item.Items.POTION);
			potionStack.set(net.minecraft.component.DataComponentTypes.POTION_CONTENTS,
					new PotionContentsComponent(Registries.POTION.getEntry(ModPotions.EXAMPLE_POTION)));
			entries.add(potionStack);
		});
		LOGGER.info("Example Fabric mod initialized");
	}
}
