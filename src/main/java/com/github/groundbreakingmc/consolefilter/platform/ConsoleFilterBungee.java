package com.github.groundbreakingmc.consolefilter.platform;

import com.github.groundbreakingmc.consolefilter.ConsoleFilterPlugin;
import com.github.groundbreakingmc.consolefilter.config.ConfigValues;
import com.github.groundbreakingmc.mylib.logger.console.Logger;
import net.md_5.bungee.api.plugin.Plugin;

import java.io.File;

public final class ConsoleFilterBungee extends Plugin {

    private ConsoleFilterPlugin handler;

    @Override
    public void onEnable() {
        this.handler = new ConsoleFilterPlugin(
                new ConfigValues(new File(super.getDataFolder(), "config.json").toPath()),
                Logger.fromBungee(this)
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
