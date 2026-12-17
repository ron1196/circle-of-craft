package io.github.ron1196.circleofcraft.client.gui.widget;

import java.util.function.Consumer;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** Option row for a boolean. The explanation is the button tooltip. */
public class ConfigToggleButton extends Button {

    private final Component name;
    private final Consumer<Boolean> onChange;
    private boolean toggled;

    public ConfigToggleButton(
            int x,
            int y,
            int width,
            int height,
            @NotNull Component name,
            boolean value,
            @Nullable Component tooltip,
            @NotNull Consumer<Boolean> onChange) {
        super(x, y, width, height, label(name, value), button -> {}, DEFAULT_NARRATION);
        this.name = name;
        this.toggled = value;
        this.onChange = onChange;
        if (tooltip != null) {
            setTooltip(Tooltip.create(tooltip));
        }
    }

    @Override
    public void onPress() {
        this.toggled = !this.toggled;
        setMessage(label(this.name, this.toggled));
        this.onChange.accept(this.toggled);
    }

    private static Component label(Component name, boolean value) {
        return CommonComponents.optionNameValue(name, value ? CommonComponents.OPTION_ON : CommonComponents.OPTION_OFF);
    }
}
