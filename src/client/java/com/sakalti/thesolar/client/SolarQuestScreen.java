package com.sakalti.thesolar.client;

import com.sakalti.thesolar.DimensionMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Compact quest journal: keeps all six progression milestones visible at common GUI sizes. */
public final class SolarQuestScreen extends Screen {
    private record Quest(Component title, boolean complete) {}

    public SolarQuestScreen() {
        super(Component.translatable("screen.thesolar.quests"));
    }

    @Override
    protected void init() {
        int panelWidth = Math.max(240, Math.min(520, this.width - 24));
        int left = (this.width - panelWidth) / 2;
        this.addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> this.onClose())
                .bounds(left + panelWidth - 88, this.height - 28, 76, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        if (this.minecraft == null || this.minecraft.player == null) return;

        int panelWidth = Math.max(240, Math.min(520, this.width - 24));
        int left = (this.width - panelWidth) / 2;
        int top = 10;
        int right = left + panelWidth;
        int bottom = this.height - 38;
        graphics.fill(left - 2, top - 2, right + 2, bottom + 2, 0xE60A101B);
        graphics.fill(left, top, right, top + 2, 0xFF7DDCFF);
        graphics.fill(left, bottom - 2, right, bottom, 0xFF7DDCFF);

        var player = this.minecraft.player;
        int level = player.experienceLevel;
        String rankKey = level >= 41 ? "screen.thesolar.rank.solar_ascendant" : level >= 26 ? "screen.thesolar.rank.celestial_knight"
                : level >= 16 ? "screen.thesolar.rank.relic_hunter" : level >= 6 ? "screen.thesolar.rank.explorer" : "screen.thesolar.rank.initiate";
        String rank = Component.translatable(rankKey).getString();
        boolean lunarSeal = hasItem(player.getInventory(), DimensionMod.LUNAR_SEAL);
        boolean martianSigil = hasItem(player.getInventory(), DimensionMod.MARTIAN_SIGIL);
        boolean inMoon = player.level().dimension().equals(DimensionMod.MOON_DIMENSION);
        boolean inMars = player.level().dimension().equals(DimensionMod.MARS_DIMENSION);

        boolean starCollector = isAdvancementDone("story/star_collector") || hasItem(player.getInventory(), DimensionMod.STAR_DUST);
        boolean reachedMoon = isAdvancementDone("story/to_the_moon") || inMoon;
        boolean seleneDefeated = isAdvancementDone("story/lunar_guardian") || lunarSeal;
        boolean reachedMars = isAdvancementDone("story/red_planet") || inMars;
        boolean aresDefeated = isAdvancementDone("story/fallen_god") || martianSigil;
        boolean solarComplete = isAdvancementDone("story/the_solar") || (seleneDefeated && aresDefeated);

        graphics.text(this.font, Component.translatable("screen.thesolar.quests.title").getString(),
                left + 12, top + 8, 0xFFFFFFFF, true);
        graphics.text(this.font, Component.translatable("screen.thesolar.quests.rank", rank, level).getString(),
                left + 12, top + 24, 0xFFFFD98A, true);
        String world = Component.translatable(inMoon ? "screen.thesolar.world.moon" : inMars ? "screen.thesolar.world.mars" : "screen.thesolar.world.overworld").getString();
        graphics.text(this.font, Component.translatable("screen.thesolar.quests.location", world).getString(),
                left + 12, top + 38, 0xFFB7C5D8, false);

        int barY = top + 53;
        int barWidth = panelWidth - 24;
        int xpFill = (int)(barWidth * Math.max(0.0F, Math.min(1.0F, player.experienceProgress)));
        graphics.fill(left + 12, barY, left + 12 + barWidth, barY + 5, 0xFF28384A);
        graphics.fill(left + 12, barY, left + 12 + xpFill, barY + 5, 0xFF73D8F5);
        graphics.text(this.font, Component.translatable("screen.thesolar.quests.main_story").getString(),
                left + 12, top + 64, 0xFF7DDCFF, true);

        Quest[] quests = {
                new Quest(Component.translatable("screen.thesolar.quest.1"), reachedMoon),
                new Quest(Component.translatable("screen.thesolar.quest.2"), starCollector),
                new Quest(Component.translatable("screen.thesolar.quest.3"), seleneDefeated),
                new Quest(Component.translatable("screen.thesolar.quest.4"), reachedMars),
                new Quest(Component.translatable("screen.thesolar.quest.5"), aresDefeated),
                new Quest(Component.translatable("screen.thesolar.quest.6"), solarComplete)
        };
        int y = top + 82;
        for (Quest quest : quests) {
            int color = quest.complete() ? 0xFF8FE3A1 : 0xFFD0D8E3;
            String mark = quest.complete() ? "✓  " : "○  ";
            graphics.text(this.font, mark + quest.title().getString(), left + 14, y, color, true);
            y += 17;
        }
        graphics.text(this.font, Component.translatable("screen.thesolar.quests.controls").getString(),
                left + 12, bottom - 14, 0xFF7D8FA6, false);
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }

    private boolean isAdvancementDone(String path) {
        if (this.minecraft == null || this.minecraft.getConnection() == null) return false;
        var advancements = this.minecraft.getConnection().getAdvancements();
        var holder = advancements.get(DimensionMod.id(path));
        if (holder == null) return false;
        var progress = advancements.progress().get(holder);
        return progress != null && progress.isDone();
    }

    private static boolean hasItem(Inventory inventory, Item item) {
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (!stack.isEmpty() && stack.is(item)) return true;
        }
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
