package io.github.ron1196.circleofcraft.client.gui.widget;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** Option row that cycles through values. The explanation is the button tooltip. */
public class ConfigCycleButton<T> extends Button {

    private final Component name;
    private final List<T> values;
    private final Function<T, Component> stringifier;
    private final Function<T, Component> tooltip;
    private final Consumer<T> onChange;
    private int index;

    public ConfigCycleButton(
            int x,
            int y,
            int width,
            int height,
            @NotNull Component name,
            @NotNull List<T> values,
            @Nullable T initial,
            @NotNull Function<T, Component> stringifier,
            @Nullable Function<T, Component> tooltip,
            @NotNull Consumer<T> onChange) {
        super(x, y, width, height, Component.empty(), button -> {}, DEFAULT_NARRATION);
        this.name = name;
        this.values = List.copyOf(values);
        this.stringifier = stringifier;
        this.tooltip = tooltip;
        this.onChange = onChange;
        this.index = Math.max(0, this.values.indexOf(initial));
        refreshLabel();
    }

    @Override
    public void onPress() {
        if (this.values.isEmpty()) {
            return;
        }
        this.index = (this.index + 1) % this.values.size();
        refreshLabel();
        this.onChange.accept(this.values.get(this.index));
    }

    private void refreshLabel() {
        if (this.values.isEmpty()) {
            return;
        }
        T value = this.values.get(this.index);
        setMessage(CommonComponents.optionNameValue(this.name, this.stringifier.apply(value)));
        if (this.tooltip != null) {
            setTooltip(Tooltip.create(this.tooltip.apply(value)));
        }
    }
}
