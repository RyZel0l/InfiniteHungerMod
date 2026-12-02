package cash.infinitehungermod.mixin;

import cash.infinitehungermod.InfiniteHungerModClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(HungerManager.class)
	public class HungerManagerMixin {

	@Shadow
	private int foodLevel;

	@Shadow
	private float saturationLevel;

	@Shadow
	private float exhaustion;

	@Inject(method = "addExhaustion", at = @At("HEAD"), cancellable = true)
	private void stopExhaustion(float exhaustion, CallbackInfo ci) {
		if (InfiniteHungerModClient.IsInfiniteHungerEnabled) {
			ci.cancel();
		}
	}

	@Inject(method = "update", at = @At("HEAD"))
	private void lockHungerValues(PlayerEntity player, CallbackInfo ci) {
		if (InfiniteHungerModClient.IsInfiniteHungerEnabled) {
			this.foodLevel = 20;
			this.saturationLevel = 20.0f;
			this.exhaustion = 0.0f;
		}
	}
}
