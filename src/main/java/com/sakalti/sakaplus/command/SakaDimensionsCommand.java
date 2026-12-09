
package com.sakalti.sakaplus.command;

import com.mojang.brigadier.CommandDispatcher;
import com.sakalti.sakaplus.dimension.SakaplusDimensions;
import com.sakalti.sakaplus.sound.SakaplusSounds;
import com.sakalti.sakaplus.registry.ModItems;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.command.CommandDispatcher;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.util.registry.RegistryKey;

public class SakaDimensionsCommand {

    private static final String KRUZIVILIM_TAG = "has_visited_kruzivilim";
    private static final String CRYOVILIM_TAG = "has_visited_cryovilim";
    private static final String VOLCANOS_TAG = "has_visited_volcanos";
    private static final String DARKENLANDS_TAG = "has_visited_darkenlands";

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("sakaplus")
            .requires(source -> source.hasPermissionLevel(0))
            .then(dimension("kruzivilim", SakaplusDimensions.KRUZIVILIM_DIMENSION_KEY,
                Items.NETHERITE_INGOT, 3, KRUZIVILIM_TAG,
                "§6クルジヴィリムへ移動しました。"))
            .then(dimension("cryovilim", SakaplusDimensions.CRYOVILIM_DIMENSION_KEY,
                ModItems.PYRONIUM_INGOT, 24, CRYOVILIM_TAG,
                "§bクライオヴィリムへ移動しました。"))
            .then(dimension("volcanos", SakaplusDimensions.VOLCANOS_DIMENSION_KEY,
                ModItems.CRYOCRYSTAL, 21, VOLCANOS_TAG,
                "§6火山世界 Volcanos へ移動しました。"))
            .then(dimension("darkenlands", SakaplusDimensions.DARKENLANDS_DIMENSION_KEY,
                ModItems.ROSITE_INGOT, 18, DARKENLANDS_TAG,
                "§5Darkenlands へ移動しました。"))
        );
    }

    private static net.minecraft.server.command.CommandManager.LiteralArgumentBuilder<ServerCommandSource> dimension(
            String name, RegistryKey<World> dimension, Item item, int required,
            String tag, String message) {

        return CommandManager.literal(name)
            .then(CommandManager.literal("iku").executes(ctx ->
                teleport(ctx.getSource(), dimension, item, required, tag, message, true)))
            .then(CommandManager.literal("modoru").executes(ctx ->
                teleport(ctx.getSource(), World.OVERWORLD, item, required, tag,
                    "§6元の世界に戻りました。", false)));
    }

    private static int teleport(
            ServerCommandSource source,
            RegistryKey<World> targetDimension,
            Item item,
            int required,
            String tag,
            String message,
            boolean firstVisitCheck) {

        ServerPlayerEntity player;

        try {
            player = source.getPlayer();
        } catch (Exception e) {
            source.sendError(Text.of("§cこのコマンドはプレイヤー専用です。"));
            return 0;
        }

        if (firstVisitCheck && !player.getScoreboardTags().contains(tag)) {
            int count = countItems(player, item);

            if (count < required) {
                player.sendMessage(Text.of(
                    "§c初回移動には " + item.getName().getString()
                    + " が " + required + "個必要です。現在: " + count + "個"
                ), false);
                return 0;
            }

            removeItems(player, item, required);
            player.addScoreboardTag(tag);
            player.sendMessage(Text.of("§6必要なアイテムを捧げ、扉が開かれました…"), false);
        }

        ServerWorld currentWorld = source.getWorld();
        ServerWorld targetWorld = player.getServer().getWorld(targetDimension);

        if (targetWorld == null) {
            player.sendMessage(Text.of("§cテレポート先ワールドが見つかりません。"), false);
            return 0;
        }

        BlockPos pos = player.getBlockPos();

        playEffect(currentWorld, player, ParticleTypes.PORTAL, 1.2F);

        int y = targetWorld.getTopY(
            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
            pos.getX(), pos.getZ()
        );

        if (y <= targetWorld.getBottomY()) {
            y = pos.getY();
        }

        player.teleport(
            targetWorld, pos.getX(), y, pos.getZ(),
            player.getYaw(), player.getPitch()
        );

        playEffect(targetWorld, player, ParticleTypes.REVERSE_PORTAL, 1.0F);
        player.sendMessage(Text.of(message), false);

        return 1;
    }

    private static void playEffect(
            ServerWorld world,
            ServerPlayerEntity player,
            net.minecraft.particle.ParticleEffect particle,
            float pitch) {

        world.playSound(
            null, player.getX(), player.getY(), player.getZ(),
            SakaplusSounds.StaffUse,
            SoundCategory.PLAYERS, 1.0F, pitch
        );

        world.spawnParticles(
            particle,
            player.getX(), player.getY() + 1.0D, player.getZ(),
            30, 0.5D, 0.5D, 0.5D, 0.5D
        );
    }

    private static int countItems(ServerPlayerEntity player, Item item) {
        return player.getInventory().main.stream()
            .filter(stack -> stack.getItem() == item)
            .mapToInt(stack -> stack.getCount())
            .sum();
    }

    private static void removeItems(ServerPlayerEntity player, Item item, int amount) {
        for (int i = 0; i < player.getInventory().main.size() && amount > 0; i++) {
            var stack = player.getInventory().main.get(i);

            if (stack.getItem() == item) {
                int take = Math.min(stack.getCount(), amount);
                stack.decrement(take);
                amount -= take;
            }
        }
    }
}
