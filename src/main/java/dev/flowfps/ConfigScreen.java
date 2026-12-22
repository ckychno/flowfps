package dev.flowfps;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import java.util.function.Supplier;

public class ConfigScreen extends Screen {
    private final Screen parent;
    private int row;

    public ConfigScreen(Screen parent) {
        super(Text.literal("FlowFPS"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        Config c = Config.INSTANCE;
        row = 0;
        option(() -> "Мод: " + onOff(c.enabled), () -> c.enabled = !c.enabled);
        option(() -> "Частиц за тик: " + c.particlesPerTick,
                () -> c.particlesPerTick = next(c.particlesPerTick, 50, 150, 400, 1000));
        option(() -> "Дальность предметов и стоек: " + c.entityDistance,
                () -> c.entityDistance = next(c.entityDistance, 24, 48, 64, 128));
        option(() -> "Дальность сундуков и табличек: " + c.blockEntityDistance,
                () -> c.blockEntityDistance = next(c.blockEntityDistance, 24, 48, 64, 128));
        option(() -> "Скрыть дождь и снег: " + onOff(c.hideWeather), () -> c.hideWeather = !c.hideWeather);
        option(() -> "FPS в фоне: " + c.backgroundFps,
                () -> c.backgroundFps = next(c.backgroundFps, 5, 15, 30, 60));
        option(() -> "Готово", this::close);
    }

    private void option(Supplier<String> label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label.get()), b -> {
            action.run();
            b.setMessage(Text.literal(label.get()));
        }).dimensions(width / 2 - 110, 40 + row++ * 24, 220, 20).build());
    }

    private static String onOff(boolean v) {
        return v ? "вкл" : "выкл";
    }

    private static int next(int current, int... values) {
        for (int v : values) if (v > current) return v;
        return values[0];
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 20, 0xFFFFFF);
    }

    @Override
    public void close() {
        Config.INSTANCE.save();
        client.setScreen(parent);
    }
}
