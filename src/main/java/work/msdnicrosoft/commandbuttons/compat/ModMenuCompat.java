package work.msdnicrosoft.commandbuttons.compat;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import work.msdnicrosoft.commandbuttons.gui.CommandGUI;

public class ModMenuCompat implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return CommandGUI::new;
    }
}
