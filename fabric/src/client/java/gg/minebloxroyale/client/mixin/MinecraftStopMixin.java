package gg.minebloxroyale.client.mixin;

import gg.minebloxroyale.client.CloseReason;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** (2.2.0) What closed the game goes in latest.log (CloseReason). */
@Mixin(Minecraft.class)
public abstract class MinecraftStopMixin {
	@Inject(method = "stop", at = @At("HEAD"))
	private void minebloxroyale$sayWhyClosing(CallbackInfo ci) {
		CloseReason.onStop();
	}
}
