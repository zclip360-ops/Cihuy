package com.example.topi;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;

public class CosmeticScreen extends Screen {
    public CosmeticScreen() {
        super(Component.literal("Menu Kosmetik"));
    }

    @Override
    protected void init() {
        int x = width / 2;
        int y = height / 2 - 40;
        addRenderableWidget(Button.builder(hatLabel(), button -> {
            Cosmetics.hat = (Cosmetics.hat + 1) % Cosmetics.HATS.size();
            button.setMessage(hatLabel());
        }).bounds(x, y, 150, 20).build());
        addRenderableWidget(Button.builder(wingLabel(), button -> {
            Cosmetics.wing = (Cosmetics.wing + 1) % Cosmetics.WINGS.size();
            button.setMessage(wingLabel());
        }).bounds(x, y + 26, 150, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Selesai"), button -> onClose())
                .bounds(x, y + 60, 150, 20).build());
    }

    private static Component hatLabel() {
        return Component.literal("Topi: " + Cosmetics.HATS.get(Cosmetics.hat).name());
    }

    private static Component wingLabel() {
        return Component.literal("Sayap: " + Cosmetics.WINGS.get(Cosmetics.wing).name());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, title, width / 2, 20, 0xFFFFFFFF);
        if (minecraft.player != null) {
            InventoryScreen.renderEntityInInventoryFollowsMouse(graphics,
                    width / 2 - 130, height / 2 - 70, width / 2 - 20, height / 2 + 70,
                    45, 0.0625F, mouseX, mouseY, minecraft.player);
        }
    }

    @Override
    public void removed() {
        Cosmetics.save();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
