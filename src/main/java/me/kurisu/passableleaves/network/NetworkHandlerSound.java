package me.kurisu.passableleaves.network;

import me.kurisu.passableleaves.PassableLeaves;
import me.kurisu.passableleaves.network.packet.SoundC2SPacket;

import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.registry.tag.BlockTags;

public class NetworkHandlerSound {
    public static void registerServer() {
        PassableLeaves.PASSABLE_LEAVES_CHANNEL.registerServerbound(SoundC2SPacket.class, (message, access) -> {
            var world = access.player().getWorld();
            if (!access.player().canInteractWithBlockAt(message.blockPos(), 1.0)
                    || !world.getBlockState(message.blockPos()).isIn(BlockTags.LEAVES)
                    || !Float.isFinite(message.intensity())) return;
            var group = BlockSoundGroup.AZALEA_LEAVES;
            float scale = Math.clamp(message.intensity(), 0.6f, 1f);
            world.playSound(null, message.blockPos(), group.getBreakSound(), SoundCategory.BLOCKS, scale, group.getPitch() * scale);
        });
    }
}
