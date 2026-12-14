package cash.infinitehungermod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;


public class InfiniteHungerModClient implements ClientModInitializer {

	public static boolean IsInfiniteHungerEnabled;
	public static MinecraftClient MC;

	private static final KeyBinding.Category CATEGORY =
			KeyBinding.Category.create(Identifier.of("infinite_hunger", "infinite_hunger"));

	@Override
	public void onInitializeClient() {

		MC = MinecraftClient.getInstance();



		KeyBinding enable_infinitehunger = KeyBindingHelper.registerKeyBinding(new KeyBinding(
				"net.cash.infinitehunger.toggleInfinteHunger",
				InputUtil.Type.KEYSYM,
				GLFW.GLFW_KEY_H,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while(enable_infinitehunger.wasPressed()) {
				IsInfiniteHungerEnabled = !IsInfiniteHungerEnabled;

				if (MC.player != null) {
					MC.player.sendMessage(Text.literal("Infinite Hunger is " + IsInfiniteHungerEnabled), false);
				}


			}

			if (IsInfiniteHungerEnabled && MC.player != null) {
				HungerManager manager = MC.player.getHungerManager();
//				manager.setExhaustion(0.0f);
				manager.setFoodLevel(20);
			}
		});

	}
}
