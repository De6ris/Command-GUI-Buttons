package work.msdnicrosoft.commandbuttons.gui;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import work.msdnicrosoft.commandbuttons.CommandButtons;
import work.msdnicrosoft.commandbuttons.data.CommandItem;
import work.msdnicrosoft.commandbuttons.data.ConfigManager;
import work.msdnicrosoft.commandbuttons.data.Text;

import java.util.ArrayList;
import java.util.List;

public class CommandGUI extends Screen {
    private enum Mode {
        RUN("run"),
        EDIT("edit"),
        DELETE("delete");

        private final Component label;

        Mode(String mode) {
            this.label = Component.translatable("mgbuttons.gui.main." + mode);
        }
    }

    @Nullable
    private final Screen parent;
    private Mode mode = Mode.RUN;
    private String query = "";
    private CommandWidgetList commands;

    public CommandGUI(@Nullable Screen parent) {
        super(Component.translatable("key.category.mgbuttons.category"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int rowWidth = Math.min(360, this.width - 24);
        int left = (this.width - rowWidth) / 2;
        int footer = this.height - 28;
        double scroll = this.commands == null ? 0 : this.commands.scrollAmount();

        this.addRenderableWidget(new StringWidget(left, 10, this.title, this.font));

        Component searchLabel = Component.translatable("mgbuttons.gui.main.search");
        EditBox search = this.addRenderableWidget(new EditBox(this.font, left, 28, rowWidth, 20, searchLabel));
        search.setHint(searchLabel);
        search.setMaxLength(Integer.MAX_VALUE);
        search.setValue(this.query);

        this.commands = this.addRenderableWidget(new CommandWidgetList(this.minecraft, this.width,
                Math.max(24, footer - 60), 54, rowWidth));
        this.refreshCommands(scroll);
        search.setResponder(value -> {
            this.query = value;
            this.refreshCommands(0);
        });

        this.addRenderableWidget(Button.builder(Component.translatable("mgbuttons.gui.main.add"),
                button -> this.minecraft.setScreenAndShow(new CommandEditGUI(this, null)))
                .bounds(left, footer, 66, 20).build());
        this.addRenderableWidget(CycleButton.builder(value -> value.label, this.mode)
                .withValues(Mode.values())
                .displayOnlyValue()
                .create(left + 70, footer, rowWidth - 134, 20,
                        Component.translatable("mgbuttons.gui.main.mode"), (button, value) -> this.mode = value));
        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .bounds(left + rowWidth - 60, footer, 60, 20).build());
    }

    private void refreshCommands(double scroll) {
        String filter = this.query.trim();
        List<CommandItem> matches = ConfigManager.getData().stream()
                .filter(item -> item.getDisplayName().contains(filter)).toList();
        int columns = Math.clamp(this.commands.getRowWidth() / 75, 1, 4);
        int buttonWidth = this.commands.getRowWidth() / columns - 4;
        List<CommandWidgetList.Row> rows = new ArrayList<>();
        for (int start = 0; start < matches.size(); start += columns) {
            List<AbstractWidget> buttons = new ArrayList<>();
            for (CommandItem item : matches.subList(start, Math.min(start + columns, matches.size()))) {
                buttons.add(Button.builder(Component.literal(item.getDisplayName()), button -> this.activate(item))
                        .size(buttonWidth, 20).build());
            }
            rows.add(new CommandWidgetList.Row(buttons));
        }
        this.commands.showRows(rows, scroll);
    }

    private void activate(CommandItem item) {
        switch (this.mode) {
            case RUN -> item.getRaw().stream().map(Text::getText).forEach(CommandButtons::send);
            case EDIT -> this.minecraft.setScreenAndShow(new CommandEditGUI(this, item));
            case DELETE -> {
                ConfigManager.remove(item);
                this.minecraft.schedule(() -> this.refreshCommands(this.commands.scrollAmount()));
            }
        }
    }

    @Override
    public void onClose() {
        this.minecraft.setScreenAndShow(this.parent);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
