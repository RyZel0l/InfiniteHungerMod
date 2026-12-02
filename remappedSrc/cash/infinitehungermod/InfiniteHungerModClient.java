package cash.infinitehungermod;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;

public class InfiniteHungerModClient implements ClientModInitializer {

	public static boolean IsInfiniteHungerEnabled;
	public static MinecraftClient MC;

	@Override
	public void onInitializeClient() {

//		InfiniteHungerMod.LOGGER.info("Example Fabric mod client initialized");

		MC = Minecraft.getInstance();

		KeyBinding
	}
}
