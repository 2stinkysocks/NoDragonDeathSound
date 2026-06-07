package me.twostinkysocks.noDragonDeathSound;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketListenerPriority;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEffect;
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public final class NoDragonDeathSound extends JavaPlugin implements PacketListener {

    @Override
    public void onPacketSend(PacketSendEvent e) {
        if(e.getPacketType() == PacketType.Play.Server.EFFECT) {
            WrapperPlayServerEffect packet = new WrapperPlayServerEffect(e);
            if(packet.getType() == 1028 && e.getPlayer() != null && ((Player)e.getPlayer()).getWorld().getEnvironment() == World.Environment.THE_END) {
                e.setCancelled(true);
            }
        }
    }


    @Override
    public void onLoad() {
        PacketEvents.setAPI(SpigotPacketEventsBuilder.build(this));
        PacketEvents.getAPI().load();

        PacketEvents.getAPI().getEventManager().registerListener(this, PacketListenerPriority.NORMAL);
    }

    @Override
    public void onEnable() {
        PacketEvents.getAPI().init();
    }

    @Override
    public void onDisable() {
        PacketEvents.getAPI().terminate();
    }
}
