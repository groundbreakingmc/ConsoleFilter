# ConsoleFilter

A lightweight, cross-platform Minecraft plugin that silences unwanted console messages and keeps your server logs clean.

Supports **Paper**, **BungeeCord**, and **Velocity**.

---

## Features

- **String filtering** — suppress messages that contain a specific substring
- **Regex (pattern) filtering** — suppress messages matching a regular expression

---

## Configuration

The config file is located at `plugins/ConsoleFilter/config.json` and is created automatically on first run with sensible defaults.

```json
{
  "strings": [
    "[ViaVersion] Your version is up to date!",
    "[AutoSaveWorld] Saving is already running!"
  ],
  "patterns": [
    ".*Fetching add uuid for player.*",
    ".*issued server command: /pl.*",
    "\\[LuckPerms\\].*took \\d+ms to load data.*"
  ]
}
```

### `strings`

A list of plain-text substrings. Any console message **containing** one of these strings will be suppressed.

### `patterns`

A list of Java regular expressions. Any console message **fully matching** one of these patterns will be suppressed.

> **Tip:** Use `.*` at the start and end of a pattern to match messages that contain your expression anywhere in the line.

---

## Building

```bash
git clone https://github.com/groundbreakingmc/ConsoleFilter
cd ConsoleFilter
./gradlew build
```

---

## License

This project is licensed under the **Apache License 2.0**. See [LICENSE](LICENSE) for details.
