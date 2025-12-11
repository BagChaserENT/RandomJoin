package bagchaser.randomjoin;

import cn.nukkit.plugin.PluginBase;

public class Core extends PluginBase {

    protected static Core instance;

    public void onLoad(){
        instance = this;
    }

    public void onEnable(){
        this.getServer().getPluginManager().registerEvents(new EventListener(), this);
    }

    public static Core getInstance(){
        return instance;
    }
}