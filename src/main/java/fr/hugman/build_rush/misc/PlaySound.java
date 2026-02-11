package fr.hugman.build_rush.misc;

import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.math.Vec3d;

public class PlaySound {
    public static void playSound(ServerPlayerEntity player, net.minecraft.registry.entry.RegistryEntry<net.minecraft.sound.SoundEvent> soundEvent, SoundCategory category, float volume, float pitch) {
        Vec3d pos = player.getEntityPos();
        player.networkHandler.sendPacket(new PlaySoundS2CPacket(soundEvent, category, pos.getX(), pos.getY(), pos.getZ(), volume, pitch, player.getEntityWorld().getRandom().nextLong()));
    }
}
