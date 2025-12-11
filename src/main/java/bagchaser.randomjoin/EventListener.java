package bagchaser.randomjoin;

import cn.nukkit.event.Listener;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.player.PlayerJoinEvent;
import cn.nukkit.event.player.PlayerRespawnEvent;

import cn.nukkit.Player;

import cn.nukkit.level.Position;

public class EventListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        if(!player.hasPlayedBefore()){
            TeleportHandler.randomTeleport(player);
        }
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event){
        Player player = event.getPlayer();
        Position bed = player.getSpawn();
        if(bed != null){
            return;
        }
        Position safe = TeleportHandler.findSafeLocation(player.getLevel());
        if(safe != null){
            event.setRespawnPosition(safe);
        }
    }
}