package com.github.groundbreakingmc.consolefilter.platform;

import com.github.groundbreakingmc.consolefilter.ConsoleFilterPlugin;
import com.github.groundbreakingmc.consolefilter.config.ConfigValues;
import com.github.groundbreakingmc.mylib.logger.console.Logger;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyPreShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;

import java.nio.file.Path;

@Plugin(id = "ConsoleFilter",
        name = "ConsoleFilter",
        version = "1.0",
        url = "https://github.com/groundbreakingmc/ConsoleFilte",
        description = "Removes unwanted console messages and keeps your logs clean.",
        authors = {"GroundbreakingMC"}
)
public class ConsoleFilterVelocity {

    private final org.slf4j.Logger logger;
    private final Path dataDirectory;
    private ConsoleFilterPlugin handler;

    @Inject
    public ConsoleFilterVelocity(org.slf4j.Logger logger, @DataDirectory Path dataDirectory) {
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        this.handler = new ConsoleFilterPlugin(
                new ConfigValues(this.dataDirectory.resolve("config.json")),
                Logger.fromVelocity(this.logger)
        );
        this.handler.init();
    }

    @Subscribe
    public void beforeProxyShutdown(ProxyPreShutdownEvent event) {
        if (this.handler != null) {
            this.handler.terminate();
        }
    }
}
