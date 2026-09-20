package work.msdnicrosoft.commandbuttons;

import com.mojang.blaze3d.platform.InputConstants;
import lombok.Getter;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.sdl.SDLKeycode;

public class CommandButtonsReference {
    @Getter
    private static final String modIdentifier = "@MOD_ID@";

    @Getter
    private static final Logger logger = LogManager.getLogger(modIdentifier);

    public static final KeyMapping OPEN_GUI_KEY_MAPPING = new KeyMapping(
            "mgbuttons.key.opengui",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_G,
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("mgbuttons", "category"))
    );
}
