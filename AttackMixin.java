package pl.rkb.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.rkb.ReverseKb;

@Mixin(MultiPlayerGameMode.class)
public class AttackMixin {
    @Inject(method = "attack", at = @At("HEAD"))
    private void before(Player player, Entity target, CallbackInfo ci) {
        rotate(player, 180f);
    }

    @Inject(method = "attack", at = @At("RETURN"))
    private void after(Player player, Entity target, CallbackInfo ci) {
        rotate(player, 0f);
    }

    private void rotate(Player player, float offset) {
        if (ReverseKb.enabled && player instanceof LocalPlayer p) {
            p.connection.send(new ServerboundMovePlayerPacket.Rot(
                    p.getYRot() + offset, p.getXRot(), p.onGround(), p.horizontalCollision));
        }
    }
}
