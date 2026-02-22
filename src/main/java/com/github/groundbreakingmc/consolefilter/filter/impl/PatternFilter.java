package com.github.groundbreakingmc.consolefilter.filter.impl;

import com.github.groundbreakingmc.consolefilter.filter.ConsoleFilter;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PatternFilter implements ConsoleFilter {

    private static final ThreadLocal<StringBuilder> STRING_BUILDER_CACHE =
            ThreadLocal.withInitial(() -> new StringBuilder(256));

    private final ThreadLocal<Matcher> matcherCache;

    public PatternFilter(Pattern pattern) {
        this.matcherCache = ThreadLocal.withInitial(() -> pattern.matcher(""));
    }

    @Override
    public boolean shouldCancel(final String message) {
        final String cleanMessage = stripAnsi(message);
        return this.matcherCache.get().reset(cleanMessage).matches();
    }

    private static String stripAnsi(final String message) {
        final int length = message.length();
        final StringBuilder sb = STRING_BUILDER_CACHE.get();
        sb.setLength(0);
        if (sb.capacity() < length) {
            sb.ensureCapacity(length);
        }

        int i = 0;
        while (i < length) {
            final char c = message.charAt(i);
            if (c == '\u001B' && i + 1 < length && message.charAt(i + 1) == '[') {
                i += 2;
                while (i < length) {
                    final char end = message.charAt(i++);
                    if (end >= 'A' && end <= 'Z' || end >= 'a' && end <= 'z') {
                        break;
                    }
                }
            } else {
                sb.append(c);
                i++;
            }
        }

        return sb.toString();
    }
}
