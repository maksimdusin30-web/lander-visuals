
package dev.lander.visuals;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class LanderMenuScreen extends Screen {

    public LanderMenuScreen() {
        super(Component.literal("LANDER VISUALS"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 45;

        addRenderableWidget(Button.builder(
            Component.literal("Combat (Бой)"),
            button -> {}
        ).bounds(centerX - 100, startY, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Visuals (Визуальные функции)"),
            button -> {}
        ).bounds(centerX - 100, startY + 28, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("HUD (Интерфейс)"),
            button -> {}
        ).bounds(centerX - 100, startY + 56, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Settings (Настройки)"),
            button -> {}
        ).bounds(centerX - 100, startY + 84, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Exit (Выйти)"),
            button -> this.minecraft.gui.setScreen(null)
        ).bounds(centerX - 100, startY + 116, 200, 22).build());
    }

    @Override
    public void extractRenderState(
        GuiGraphicsExtractor graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        graphics.fill(
            0, 0, this.width, this.height,
            0xF0080615
        );

        String title = "LANDER VISUALS";
        graphics.text(
            this.font,
            title,
            (this.width - this.font.width(title)) / 2,
            this.height / 2 - 85,
            0xFFB56CFF,
            true
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
