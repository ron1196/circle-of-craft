package io.github.ron1196.circleofcraft.client.gui;

import io.github.ron1196.circleofcraft.client.gui.widget.ConfigCycleButton;
import io.github.ron1196.circleofcraft.config.CircleOfCraftConfig;
import io.github.ron1196.circleofcraft.config.CircleOfCraftConfig.RafikiTreeSpawn;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** Config screen opened from the Mods menu. Add a row in {@link #fillList()} for each new option. */
public class CircleOfCraftConfigScreen extends Screen {

    private final Screen parent;
    private ConfigList list;

    public CircleOfCraftConfigScreen(Screen parent) {
        super(Component.translatable("circleofcraft.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.list = new ConfigList(this.minecraft, this.width, this.height, 32, this.height - 32, 25);
        fillList();
        addWidget(this.list);

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
                .bounds(this.width / 2 - 100, this.height - 27, 200, 20)
                .build());
    }

    private void fillList() {
        this.list.clear();
        this.list.addBig(new ConfigCycleButton<>(
                this.width / 2 - 155,
                0,
                310,
                20,
                Component.translatable("circleofcraft.config.rafiki_tree_spawn"),
                List.of(RafikiTreeSpawn.RANDOM, RafikiTreeSpawn.ORIGIN),
                CircleOfCraftConfig.COMMON.rafikiTreeSpawn.get(),
                CircleOfCraftConfigScreen::spawnLabel,
                CircleOfCraftConfigScreen::spawnTooltip,
                value -> CircleOfCraftConfig.COMMON.rafikiTreeSpawn.set(value)));
    }

    @Override
    public void render(@NotNull GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        this.list.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 8, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        CircleOfCraftConfig.SPEC.save();
        if (this.minecraft != null) {
            this.minecraft.setScreen(this.parent);
        }
    }

    private static Component spawnLabel(RafikiTreeSpawn spawn) {
        return Component.translatable(
                "circleofcraft.config.rafiki_tree_spawn." + spawn.name().toLowerCase(Locale.ROOT));
    }

    private static Component spawnTooltip(RafikiTreeSpawn spawn) {
        return Component.translatable(
                "circleofcraft.config.rafiki_tree_spawn." + spawn.name().toLowerCase(Locale.ROOT) + ".tooltip");
    }

    private static final class ConfigList extends ContainerObjectSelectionList<ConfigList.Entry> {

        private ConfigList(@NotNull Minecraft minecraft, int width, int height, int y0, int y1, int itemHeight) {
            super(minecraft, width, height, y0, y1, itemHeight);
            this.centerListVertically = false;
        }

        private void clear() {
            clearEntries();
        }

        private void addBig(AbstractWidget widget) {
            addEntry(Entry.big(widget));
        }

        @SuppressWarnings("unused")
        private void addSmall(AbstractWidget left, @Nullable AbstractWidget right) {
            addEntry(Entry.small(left, right));
        }

        @Override
        public int getRowWidth() {
            return 400;
        }

        @Override
        protected int getScrollbarPosition() {
            return super.getScrollbarPosition() + 32;
        }

        private static final class Entry extends ContainerObjectSelectionList.Entry<Entry> {

            private final List<AbstractWidget> children;

            private Entry(List<AbstractWidget> children) {
                this.children = children;
            }

            private static Entry big(AbstractWidget widget) {
                return new Entry(List.of(widget));
            }

            private static Entry small(AbstractWidget left, @Nullable AbstractWidget right) {
                return right == null ? new Entry(List.of(left)) : new Entry(List.of(left, right));
            }

            @Override
            public void render(
                    @NotNull GuiGraphics graphics,
                    int index,
                    int top,
                    int left,
                    int width,
                    int height,
                    int mouseX,
                    int mouseY,
                    boolean hovering,
                    float partialTick) {
                for (AbstractWidget widget : this.children) {
                    widget.setY(top);
                    widget.render(graphics, mouseX, mouseY, partialTick);
                }
            }

            @Override
            public @NotNull List<? extends GuiEventListener> children() {
                return this.children;
            }

            @Override
            public @NotNull List<? extends NarratableEntry> narratables() {
                return this.children;
            }
        }
    }
}
