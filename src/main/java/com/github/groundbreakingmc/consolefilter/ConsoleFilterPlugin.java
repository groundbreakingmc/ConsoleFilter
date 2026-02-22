package com.github.groundbreakingmc.consolefilter;

import com.github.groundbreakingmc.consolefilter.config.ConfigValues;
import com.github.groundbreakingmc.consolefilter.manager.CustomFilter;
import com.github.groundbreakingmc.mylib.logger.console.Logger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Filter;
import org.jetbrains.annotations.NotNull;

public final class ConsoleFilterPlugin {

    private final ConfigValues configValues;
    private final Logger logger;
    private final Filter filter;

    public ConsoleFilterPlugin(@NotNull ConfigValues configValues,
                               @NotNull Logger logger) {
        this.configValues = configValues;
        this.logger = logger;
        this.filter = new CustomFilter(configValues);
    }

    public void init() {
        try {
            this.configValues.setup();
            this.filter.initialize();
            ((org.apache.logging.log4j.core.Logger) LogManager.getRootLogger())
                    .addFilter(this.filter);
        } catch (final Throwable th) {
            this.logger.warning("Failed to initialize plugin: " + th.getMessage());
            this.terminate();
        }
    }

    public void terminate() {
        this.filter.stop();
    }
}
