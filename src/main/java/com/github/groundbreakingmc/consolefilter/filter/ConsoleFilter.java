package com.github.groundbreakingmc.consolefilter.filter;

public interface ConsoleFilter {

    boolean shouldCancel(String message);
}
