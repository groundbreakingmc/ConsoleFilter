package com.github.groundbreakingmc.consolefilter.config;

import com.github.groundbreakingmc.consolefilter.filter.ConsoleFilter;
import com.github.groundbreakingmc.consolefilter.filter.impl.PatternFilter;
import com.github.groundbreakingmc.consolefilter.filter.impl.StringFilter;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class ConfigValues {

    private final Path pathToConf;
    private List<ConsoleFilter> consoleFilters;

    public ConfigValues(@NotNull Path pathToConf) {
        this.pathToConf = pathToConf;
    }

    public void setup() throws IOException {
        final Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        this.saveIfNotExists(gson);

        final String json = Files.readString(this.pathToConf);
        final JsonObject root = gson.fromJson(json, JsonObject.class);

        final List<ConsoleFilter> filters = new ArrayList<>();

        if (root.has("strings")) {
            final JsonArray strings = root.getAsJsonArray("strings");
            strings.forEach(el ->
                    filters.add(new StringFilter(el.getAsString()))
            );
        }

        if (root.has("patterns")) {
            final JsonArray patterns = root.getAsJsonArray("patterns");
            patterns.forEach(el -> filters.add(new PatternFilter(
                    Pattern.compile(el.getAsString())
            )));
        }

        this.consoleFilters = ImmutableList.copyOf(filters);
    }

    private void saveIfNotExists(Gson gson) throws IOException {
        if (Files.notExists(this.pathToConf)) {
            Files.createDirectories(this.pathToConf.getParent());

            final JsonObject root = new JsonObject();

            final JsonArray strings = new JsonArray();
            strings.add("[ViaVersion] Your version is up to date!");
            strings.add("[AutoSaveWorld] Saving is already running!");

            final JsonArray patterns = new JsonArray();
            patterns.add(".*Fetching add uuid for player.*");
            patterns.add(".*issued server command: /pl.*");
            patterns.add("\\[LuckPerms\\].*took \\d+ms to load data.*");

            root.add("strings", strings);
            root.add("patterns", patterns);

            Files.writeString(this.pathToConf, gson.toJson(root));
        }
    }

    public @NotNull List<ConsoleFilter> consoleFilters() {
        return this.consoleFilters;
    }
}
