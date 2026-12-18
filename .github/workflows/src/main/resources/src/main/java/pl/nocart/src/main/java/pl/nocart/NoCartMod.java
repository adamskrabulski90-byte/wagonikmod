package pl.nocart;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import org.lwjgl.glfw.GLFW;

public class NoCartMod implements ClientModInitializer {
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        NoCartConfig.load();

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nocartinteract.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_K,
                "category.nocartinteract"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                NoCartConfig.enabled = !NoCartConfig.enabled;
                NoCartConfig.save();
                if (client.player != null) {
                    client.player.sendMessage(Text.literal(
                            "Blokada wagoników: " + (NoCartConfig.enabled ? "§aWŁĄCZONA" : "§cWYŁĄCZONA")), true);
                }
            }
        });

        // Każdy wagonik (zwykły, skrzynka, piec, hopper, TNT, spawner, command block).
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (NoCartConfig.enabled && entity instanceof AbstractMinecartEntity) {
                return ActionResult.FAIL;
            }
            return ActionResult.PASS;
        });
    }
}
