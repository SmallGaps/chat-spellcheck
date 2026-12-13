package dev.chatspellcheck.gametest.mixin;

import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Test runs only: the game window is created hidden and stays hidden, so tests never pop up on screen. */
@Mixin(Window.class)
public class HiddenWindowMixin {
	@Inject(method = "show", at = @At("HEAD"), cancellable = true, require = 0)
	private void chatspellcheckTest$stayHidden(CallbackInfo ci) {
		ci.cancel();
	}
}
