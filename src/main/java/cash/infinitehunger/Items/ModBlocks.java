package cash.infinitehunger.Items;

import cash.infinitehunger.infinitehunger;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;

public final class ModBlocks {
	private ModBlocks() {}
	public static final Block EXAMPLE_BLOCK = register("example_block");
	private static Block register(String name) {
		Block block = Registry.register(Registries.BLOCK, infinitehunger.id(name),
				new Block(AbstractBlock.Settings.create().strength(2.0F).requiresTool().sounds(BlockSoundGroup.STONE)));
		Registry.register(Registries.ITEM, infinitehunger.id(name), new BlockItem(block, new Item.Settings()));
		return block;
	}
	public static void initialize() {
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> entries.add(EXAMPLE_BLOCK));
	}
}
