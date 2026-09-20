package work.msdnicrosoft.commandbuttons.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.commands.CommandBuildContext;
import work.msdnicrosoft.commandbuttons.data.ConfigManager;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class CommandReload {
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext context) {
        dispatcher.register(
                literal("mgbuttons")
                        .then(
                                literal("reload")
                                        .executes(ctx -> reload(ctx.getSource()))
                        )
        );
    }

    private static int reload(FabricClientCommandSource source) {
        ConfigManager.init();

        return Command.SINGLE_SUCCESS;
    }
}
