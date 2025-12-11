package bagchaser.randomjoin;

import java.util.Random;

import cn.nukkit.Player;

import cn.nukkit.block.Block;

import cn.nukkit.level.Level;
import cn.nukkit.level.Position;

public class TeleportHandler {

    private static final int RADIUS = 500;
    private static final Random random = new Random();

    public static void randomTeleport(Player player){
        Position position = findSafeLocation(player.getLevel());
        if(position != null){
            player.teleport(position);
        }
    }

    public static Position findSafeLocation(Level level){
        for(int i = 0; i < 40; i++){
            int x = random.nextInt(RADIUS * 2) - RADIUS;
            int z = random.nextInt(RADIUS * 2) - RADIUS;
            int y = level.getHighestBlockAt(x, z);
            if(y <= 0) continue;
            Block ground = level.getBlock(x, y - 1, z);
            Block space1 = level.getBlock(x, y, z);
            Block space2 = level.getBlock(x, y + 1, z);
            if(!ground.isSolid()) continue;
            if(!space1.canPassThrough() || !space2.canPassThrough()) continue;
            if(!isUnsafe(ground)) continue;
            return new Position(x + 0.5, y, z + 0.5, level);
        }
        return null;
    }

    private static boolean isUnsafe(Block block){
        switch(block.getId()){
            case Block.LAVA:
            case Block.STILL_LAVA:
            case Block.WATER:
            case Block.STILL_WATER:
            case Block.CACTUS:
            case Block.FIRE:
                return true;
            default:
                return false;
        }
    }
}