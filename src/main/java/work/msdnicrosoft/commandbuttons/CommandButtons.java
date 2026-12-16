package work.msdnicrosoft.commandbuttons;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;
import work.msdnicrosoft.commandbuttons.command.CommandReload;
import work.msdnicrosoft.commandbuttons.data.ConfigManager;
import work.msdnicrosoft.commandbuttons.gui.CommandGUI;

public class CommandButtons implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ConfigManager.init();

        KeyMapping keyBinding = KeyMappingHelper.registerKeyMapping(CommandButtonsReference.OPEN_GUI_KEY_MAPPING);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (keyBinding.consumeClick()) {
                if (client.gui.screen() == null) {
                    client.setScreenAndShow(new CommandGUI(null));
                }
            }
        });

        ClientCommandRegistrationCallback.EVENT.register(CommandReload::register);
    }

    public static void send(@NotNull String text) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || text.trim().isEmpty()) {
            return;
        }
        if (text.startsWith("/")) {
            player.connection.sendCommand(text.substring(1).trim());
        } else {
            player.connection.sendChat(text.trim());
        }
    }
}
