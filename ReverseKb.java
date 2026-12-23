package pl.rkb;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class ReverseKb implements ClientModInitializer {
    public static boolean enabled = true;

    @Override
    public void onInitializeClient() {
        KeyMapping key = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "Reverse KB", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_K, "Reverse KB"));
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (key.consumeClick()) {
                enabled = !enabled;
                if (mc.player != null)
                    mc.player.displayClientMessage(Component.literal("Reverse KB: " + (enabled ? "ON" : "OFF")), true);
            }
        });
    }
}
