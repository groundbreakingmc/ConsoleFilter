package com.github.groundbreakingmc.consolefilter.filter.impl;

import com.github.groundbreakingmc.consolefilter.filter.ConsoleFilter;

public final class StringFilter implements ConsoleFilter {

    private final String string;

    public StringFilter(String string) {
        this.string = string;
    }

    @Override
    public boolean shouldCancel(String message) {
        return message.contains(this.string);
    }
}
