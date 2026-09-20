package work.msdnicrosoft.commandbuttons.gui;

import io.github.cottonmc.cotton.gui.GuiDescription;
import io.github.cottonmc.cotton.gui.client.CottonClientScreen;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.sdl.SDLKeycode;

@Getter
@Setter
public class WrapperCommandGUIScreen extends CottonClientScreen {
    @Nullable
    private Runnable closeCallback;
    @Nullable
    private Screen parent;
    @Nullable
    private Runnable returnAction;

    public WrapperCommandGUIScreen(GuiDescription description) {
        super(description);
    }

    @Override
    public void removed() {
        if (this.closeCallback != null) {
            closeCallback.run();
        }
        super.removed();
    }

    @Override
    public boolean keyPressed(KeyEvent input) {
        // Support for returning to previous screens.
        boolean isEscapeKey = input.key() == SDLKeycode.SDLK_ESCAPE;
        if (isEscapeKey && this.parent != null) {
            Minecraft.getInstance().setScreenAndShow(this.parent);
            if (this.returnAction != null) {
                this.returnAction.run();
            }
            return true;
        }
        return super.keyPressed(input);
    }
}