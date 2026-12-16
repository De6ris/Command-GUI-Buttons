package work.msdnicrosoft.commandbuttons.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;

import java.util.List;
import java.util.function.Consumer;

final class CommandWidgetList extends ContainerObjectSelectionList<CommandWidgetList.Row> {
    private final int rowWidth;

    CommandWidgetList(Minecraft minecraft, int screenWidth, int height, int y, int rowWidth) {
        super(minecraft, screenWidth, height, y, 24);
        this.rowWidth = rowWidth;
        this.centerListVertically = false;
    }

    @Override
    public int getRowWidth() {
        return this.rowWidth;
    }

    @Override
    protected int scrollBarX() {
        return this.getRowRight() + 2;
    }

    void showRows(List<Row> rows, double scroll) {
        this.setFocused(null);
        this.replaceEntries(rows);
        this.setScrollAmount(scroll);
    }

    static final class Row extends ContainerObjectSelectionList.Entry<Row> {
        private final List<AbstractWidget> widgets;

        Row(List<AbstractWidget> widgets) {
            this.widgets = widgets;
        }

        @Override
        public List<AbstractWidget> children() {
            return this.widgets;
        }

        @Override
        public List<AbstractWidget> narratables() {
            return this.widgets;
        }

        @Override
        public void visitWidgets(Consumer<AbstractWidget> visitor) {
            this.widgets.forEach(visitor);
        }

        @Override
        public void setX(int x) {
            super.setX(x);
            int widgetX = this.getContentX();
            for (AbstractWidget widget : this.widgets) {
                widget.setX(widgetX);
                widgetX += widget.getWidth() + 4;
            }
        }

        @Override
        public void setY(int y) {
            super.setY(y);
            for (AbstractWidget widget : this.widgets) {
                widget.setY(this.getContentY());
            }
        }

        @Override
        public void extractContent(GuiGraphicsExtractor graphics, boolean hovered) {
            for (AbstractWidget widget : this.widgets) {
                widget.extractRenderState(graphics);
            }
        }
    }
}
