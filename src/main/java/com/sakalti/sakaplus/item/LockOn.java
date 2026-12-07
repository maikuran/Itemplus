
package com.sakalti.sakaplus.item;

import com.sakalti.sakaplus.entity.BeamAttack;
import com.sakalti.sakaplus.sound.SakaplusSounds;
import com.sakalti.sakaplus.client.item.GunRecoil;
import com.sakalti.sakaplus.effect.ModEffects;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class LockOn extends Gun {

    // =========================================================
    // CONFIGURATION
    // =========================================================

    public static final int MAX_DURABILITY = 500;

    public static final float BEAM_DAMAGE = 42.0F;

    public static final float BEAM_SPEED = 3.5F;

    public static final int BEAM_COLOR = 0xFF5A20;

    public static final int COOLDOWN_TICKS = 20;

    public static final int RELOAD_COOLDOWN = 20;

    public static final int MAX_AMMO = 3;

    // =========================================================
    // BEAM CUSTOM SETTINGS
    // =========================================================

    public static final boolean RESET_INVULNERABILITY = true;

    public static final float SPREAD_ANGLE = 0.0F;

    public static final float PITCH_OFFSET = 0.0F;

    public static final int EFFECT_DURATION = 60;

    public static final int EFFECT_AMPLIFIER = 0;

    // =========================================================
    // RECOIL
    // =========================================================

    public static final float RECOIL_STRENGTH = 6.0F;

    public static final float RECOIL_RECOVERY_SPEED = 0.16F;

    public static final float RECOIL_MAX_ANGLE = 22.0F;

    // =========================================================
    // NBT
    // =========================================================

    private static final String AMMO_KEY = "lock_on_ammo";

    // =========================================================
    // NETWORK
    // =========================================================

    public static final Identifier RELOAD_PACKET =
            new Identifier("sakaplus", "lock_on_reload");

    private static boolean serverRegistered = false;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public LockOn(Settings settings) {
        super(settings, MAX_DURABILITY);
    }

    // =========================================================
    // SERVER PACKET REGISTRATION
    // =========================================================

    public static void registerServer() {

        if (serverRegistered) {
            return;
        }

        serverRegistered = true;

        ServerPlayNetworking.registerGlobalReceiver(
                RELOAD_PACKET,
                (server, player, handler, buf, responseSender) -> {

                    server.execute(() -> {

                        ItemStack main = player.getMainHandStack();

                        ItemStack off = player.getOffHandStack();

                        ItemStack rifle = ItemStack.EMPTY;

                        if (main.getItem() instanceof LockOn) {
                            rifle = main;
                        } else if (off.getItem() instanceof LockOn) {
                            rifle = off;
                        }

                        if (rifle.isEmpty()) {
                            return;
                        }

                        reload(player, rifle);
                    });
                }
        );
    }

    // =========================================================
    // RIGHT CLICK: SHOOT
    // =========================================================

    @Override
    public TypedActionResult<ItemStack> use(
            World world,
            PlayerEntity user,
            Hand hand
    ) {

        ItemStack stack = user.getStackInHand(hand);

        int ammo = getAmmo(stack);

        // AMMO CHECK

        if (ammo <= 0) {

            if (!world.isClient) {

                world.playSound(
                        null,
                        user.getX(),
                        user.getY(),
                        user.getZ(),
                        SoundEvents.BLOCK_NOTE_BLOCK_BASS,
                        SoundCategory.PLAYERS,
                        0.5F,
                        0.8F
                );
            }

            return TypedActionResult.fail(stack);
        }

        // COOLDOWN CHECK

        if (user.getItemCooldownManager().isCoolingDown(this)) {
            return TypedActionResult.fail(stack);
        }

        user.getItemCooldownManager().set(
                this,
                COOLDOWN_TICKS
        );

        // CLIENT RECOIL

        if (world.isClient) {

            GunRecoil.recoil(
                    RECOIL_STRENGTH,
                    RECOIL_RECOVERY_SPEED,
                    RECOIL_MAX_ANGLE
            );

            return TypedActionResult.success(stack, true);
        }

        // SERVER SHOOT

        BeamAttack.shootCustom(
                user,
                BEAM_SPEED,
                BEAM_DAMAGE,
                BEAM_COLOR,
                RESET_INVULNERABILITY,
                SPREAD_ANGLE,
                PITCH_OFFSET,
                0.0D,
                0.0F,
                ModEffects.PARALYZE,
                EFFECT_DURATION,
                EFFECT_AMPLIFIER
        );

        // DECREASE AMMO

        decrementAmmo(stack);

        // SHOOT SOUND

        world.playSound(
                null,
                user.getX(),
                user.getY(),
                user.getZ(),
                SakaplusSounds.Shoot,
                SoundCategory.PLAYERS,
                1.0F,
                1.35F
        );

        // DURABILITY

        if (!user.getAbilities().creativeMode) {

            stack.damage(
                    1,
                    user,
                    player -> player.sendToolBreakStatus(hand)
            );
        }

        return TypedActionResult.success(stack, false);
    }

    // =========================================================
    // RELOAD
    // =========================================================

    public static boolean reload(
            PlayerEntity player,
            ItemStack stack
    ) {

        if (player.getWorld().isClient) {
            return false;
        }

        if (!(stack.getItem() instanceof LockOn)) {
            return false;
        }

        if (getAmmo(stack) >= MAX_AMMO) {
            return false;
        }

        if (player.getItemCooldownManager()
                .isCoolingDown(stack.getItem())) {
            return false;
        }

        // MATERIAL CHECK

        if (!player.getAbilities().creativeMode) {

            PlayerInventory inventory = player.getInventory();

            if (countItem(inventory, Items.MAGMA_CREAM) < 3) {
                return false;
            }

            consumeItem(inventory, Items.MAGMA_CREAM, 3);
        }

        // FILL AMMO

        stack.getOrCreateNbt().putInt(
                AMMO_KEY,
                MAX_AMMO
        );

        // RELOAD COOLDOWN

        player.getItemCooldownManager().set(
                stack.getItem(),
                RELOAD_COOLDOWN
        );

        // RELOAD SOUND

        player.getWorld().playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SakaplusSounds.Magazine,
                SoundCategory.PLAYERS,
                1.0F,
                1.3F
        );

        return true;
    }

    // =========================================================
    // INVENTORY MATERIAL COUNT
    // =========================================================

    private static int countItem(
            PlayerInventory inventory,
            net.minecraft.item.Item item
    ) {

        int count = 0;

        for (int i = 0; i < inventory.size(); i++) {

            ItemStack inventoryStack = inventory.getStack(i);

            if (inventoryStack.isOf(item)) {
                count += inventoryStack.getCount();
            }
        }

        return count;
    }

    // =========================================================
    // CONSUME MATERIALS
    // =========================================================

    private static void consumeItem(
            PlayerInventory inventory,
            net.minecraft.item.Item item,
            int amount
    ) {

        int remaining = amount;

        for (int i = 0; i < inventory.size(); i++) {

            if (remaining <= 0) {
                break;
            }

            ItemStack inventoryStack = inventory.getStack(i);

            if (!inventoryStack.isOf(item)) {
                continue;
            }

            int consume = Math.min(
                    remaining,
                    inventoryStack.getCount()
            );

            inventoryStack.decrement(consume);

            remaining -= consume;
        }

        inventory.markDirty();
    }

    // =========================================================
    // GET AMMO
    // =========================================================

    public static int getAmmo(ItemStack stack) {

        if (!stack.hasNbt()
                || !stack.getNbt().contains(AMMO_KEY)) {
            return MAX_AMMO;
        }

        return Math.max(
                0,
                Math.min(
                        MAX_AMMO,
                        stack.getNbt().getInt(AMMO_KEY)
                )
        );
    }

    // =========================================================
    // DECREASE AMMO
    // =========================================================

    private static void decrementAmmo(ItemStack stack) {

        int ammo = getAmmo(stack);

        stack.getOrCreateNbt().putInt(
                AMMO_KEY,
                Math.max(0, ammo - 1)
        );
    }

    // =========================================================
    // INITIAL AMMO
    // =========================================================

    public static void initializeAmmo(ItemStack stack) {

        if (!stack.hasNbt()
                || !stack.getNbt().contains(AMMO_KEY)) {

            stack.getOrCreateNbt().putInt(
                    AMMO_KEY,
                    MAX_AMMO
            );
        }
    }

    // =========================================================
    // TOOLTIP
    // =========================================================

    @Override
    public void appendTooltip(
            ItemStack stack,
            World world,
            List<Text> tooltip,
            TooltipContext context
    ) {

        tooltip.add(
                Text.of(
                        "弾数: " + getAmmo(stack) + " / " + MAX_AMMO
                )
        );

        tooltip.add(Text.of("Jキー: リロード"));

        tooltip.add(Text.of("右クリック: 射撃"));

        tooltip.add(Text.of("ダメージ: " + BEAM_DAMAGE));

        tooltip.add(Text.of("クールダウン: 1秒"));

        tooltip.add(Text.of("効果: 麻痺"));

        tooltip.add(Text.of("リロード: マグマクリーム3個"));

        tooltip.add(Text.of("耐久値: " + MAX_DURABILITY));

        tooltip.add(Text.of("反動: " + RECOIL_STRENGTH));
    }
}
