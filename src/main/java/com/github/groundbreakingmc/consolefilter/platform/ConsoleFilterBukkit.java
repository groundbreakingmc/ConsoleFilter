package com.github.groundbreakingmc.consolefilter.platform;

import com.github.groundbreakingmc.consolefilter.ConsoleFilterPlugin;
import com.github.groundbreakingmc.consolefilter.config.ConfigValues;
import com.github.groundbreakingmc.mylib.logger.console.Logger;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class ConsoleFilterBukkit extends JavaPlugin {

    private ConsoleFilterPlugin handler;

    @Override
    public void onEnable() {
        this.handler = new ConsoleFilterPlugin(
                new ConfigValues(new File(super.getDataFolder(), "config.json").toPath()),
                Logger.fromBukkit(this)
        );
        this.handler.init();
    }

    @Override
    public void onDisable() {
        if (this.handler != null) {
            this.handler.terminate();
        }
    }
}
