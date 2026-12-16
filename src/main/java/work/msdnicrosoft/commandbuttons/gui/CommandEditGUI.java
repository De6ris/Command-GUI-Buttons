package work.msdnicrosoft.commandbuttons.gui;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import work.msdnicrosoft.commandbuttons.data.CommandItem;
import work.msdnicrosoft.commandbuttons.data.ConfigManager;
import work.msdnicrosoft.commandbuttons.data.Text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CommandEditGUI extends Screen {
    private final CommandGUI parent;
    private final CommandItem item;
    private final boolean creating;
    private String pendingCommand = "";
    private CommandWidgetList commands;
    private EditBox input;
    private Button add;

    CommandEditGUI(CommandGUI parent, @Nullable CommandItem item) {
        super(Component.translatable(item == null ? "mgbuttons.gui.edit.create" : "mgbuttons.gui.edit.title"));
        this.parent = parent;
        this.creating = item == null;
        this.item = this.creating ? new CommandItem("", new ArrayList<>()) : item;
    }

    @Override
    protected void init() {
        int rowWidth = Math.min(340, this.width - 24);
        int left = (this.width - rowWidth) / 2;
        int footer = this.height - 28;
        int addX = left + rowWidth - 88;
        double scroll = this.commands == null ? 0 : this.commands.scrollAmount();

        this.addRenderableWidget(new StringWidget(left, 10, this.title, this.font));
        EditBox name = this.createField(Component.translatable("mgbuttons.gui.edit.name"), rowWidth,
                this.item.getDisplayName());
        name.setPosition(left, 28);
        name.setResponder(this.item::setDisplayName);
        this.addRenderableWidget(name);

        this.commands = this.addRenderableWidget(new CommandWidgetList(this.minecraft, this.width,
                Math.max(24, footer - 60), 54, rowWidth));
        this.refreshCommands(scroll);

        this.input = this.createField(Component.translatable("mgbuttons.gui.edit.type"), addX - left - 4,
                this.pendingCommand);
        this.input.setPosition(left, footer);
        this.addRenderableWidget(this.input);

        this.add = this.addRenderableWidget(this.rowButton("+", "add", this::addCommand));
        this.add.setPosition(addX, footer);
        this.add.active = !this.pendingCommand.isBlank();
        this.input.setResponder(value -> {
            this.pendingCommand = value;
            this.add.active = !value.isBlank();
        });

        this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .bounds(left + rowWidth - 60, footer, 60, 20).build());
    }

    private EditBox createField(Component label, int width, String value) {
        EditBox field = new EditBox(this.font, width, 20, label);
        field.setHint(label);
        field.setMaxLength(Integer.MAX_VALUE);
        field.setValue(value);
        return field;
    }

    private Button rowButton(String symbol, String action, Runnable callback) {
        Component label = Component.translatable("mgbuttons.gui.edit." + action);
        return Button.builder(Component.literal(symbol), button -> callback.run())
                .size(20, 20)
                .tooltip(Tooltip.create(label))
                .createNarration(defaultMessage -> label.copy())
                .build();
    }

    private void refreshCommands(double scroll) {
        List<CommandWidgetList.Row> rows = new ArrayList<>();
        List<Text> entries = this.item.getRaw();
        for (int index = 0; index < entries.size(); index++) {
            Text entry = entries.get(index);
            int rowIndex = index;
            EditBox command = this.createField(Component.translatable("mgbuttons.gui.edit.type_with_index", index + 1),
                    this.commands.getRowWidth() - 76, entry.getText());
            command.setResponder(entry::setText);
            Button up = this.rowButton("↑", "up", () -> this.moveCommand(rowIndex, -1));
            up.active = index > 0;
            Button down = this.rowButton("↓", "down", () -> this.moveCommand(rowIndex, 1));
            down.active = index < entries.size() - 1;
            Button delete = this.rowButton("×", "delete", () -> {
                entries.remove(rowIndex);
                this.queueRefresh();
            });
            rows.add(new CommandWidgetList.Row(List.of(command, up, down, delete)));
        }
        this.commands.showRows(rows, scroll);
    }

    private void moveCommand(int index, int direction) {
        Collections.swap(this.item.getRaw(), index, index + direction);
        this.queueRefresh();
    }

    private void queueRefresh() {
        this.minecraft.schedule(() -> this.refreshCommands(this.commands.scrollAmount()));
    }

    private void addCommand() {
        if (this.pendingCommand.isBlank()) {
            return;
        }

        this.item.getRaw().add(new Text(this.pendingCommand.trim()));
        this.input.setValue("");
        this.refreshCommands(Double.POSITIVE_INFINITY);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (this.input.isFocused() && event.isConfirmation() && this.add.active) {
            this.addCommand();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        this.minecraft.setScreenAndShow(this.parent);
    }

    @Override
    public void removed() {
        if (this.creating) {
            ConfigManager.add(this.item);
        } else {
            ConfigManager.save();
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
