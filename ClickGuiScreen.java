package dev.nova.client.gui;

import dev.nova.client.NovaClient;
import dev.nova.client.module.Category;
import dev.nova.client.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 330;
    private static final int PANEL_H = 230;
    private final List<Row> rows = new ArrayList<>();

    public ClickGuiScreen() {
        super(Text.literal("NovaClient"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = (width - PANEL_W) / 2;
        int top = (height - PANEL_H) / 2;

        context.fill(left, top, left + PANEL_W, top + PANEL_H, 0xF0141720);
        context.fill(left, top, left + PANEL_W, top + 28, 0xFF222A3A);
        context.drawTextWithShadow(textRenderer, "NOVA CLIENT", left + 12, top + 9, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, "RIGHT SHIFT  •  CLOSE", left + 190, top + 10, 0xFF9AA8BD);

        rows.clear();
        int y = top + 40;
        int colW = 145;
        Category[] categories = Category.values();

        for (int c = 0; c < categories.length; c++) {
            int x = left + 12 + (c % 2) * 155;
            int sectionY = y + (c / 2) * 88;
            Category category = categories[c];
            context.drawTextWithShadow(textRenderer, category.title().toUpperCase(), x, sectionY, 0xFF8FA8D8);

            int moduleY = sectionY + 17;
            for (Module module : NovaClient.MODULES.byCategory(category)) {
                int rowRight = x + colW;
                context.fill(x, moduleY, rowRight, moduleY + 22,
                        module.isEnabled() ? 0xFF294D43 : 0xFF252B36);
                context.drawTextWithShadow(textRenderer, module.name(), x + 7, moduleY + 7, 0xFFE8EDF5);
                String state = module.isEnabled() ? "ON" : "OFF";
                int stateColor = module.isEnabled() ? 0xFF70E0A3 : 0xFF9AA3B2;
                context.drawTextWithShadow(textRenderer, state,
                        rowRight - 25, moduleY + 7, stateColor);
                rows.add(new Row(x, moduleY, rowRight, moduleY + 22, module));
                moduleY += 26;
            }
        }

        context.drawTextWithShadow(textRenderer, "Click a module to toggle it",
                left + 12, top + PANEL_H - 16, 0xFF9AA3B2);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            for (Row row : rows) {
                if (mouseX >= row.left && mouseX <= row.right
                        && mouseY >= row.top && mouseY <= row.bottom) {
                    row.module.toggle();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private record Row(int left, int top, int right, int bottom, Module module) {}
}
