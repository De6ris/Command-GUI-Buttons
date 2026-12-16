package work.msdnicrosoft.commandbuttons;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CommandButtonsReference {
    private static final String modIdentifier = "mgbuttons";

    private static final Logger logger = LogManager.getLogger(modIdentifier);

    public static Logger getLogger() {
        return logger;
    }

    public static final KeyMapping OPEN_GUI_KEY_MAPPING = new KeyMapping(
            "mgbuttons.key.opengui",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_G,
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(modIdentifier, "category"))
    );
}
