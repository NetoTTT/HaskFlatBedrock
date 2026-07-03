# HaskFlatBedrock

A lightweight Spigot 1.8.8 plugin that replaces the default multi-layer bedrock generation with a single flat bedrock layer at Y=0. Designed to complement Multiverse.

## Features

- Single bedrock layer at Y=0 — layers 1–4 are replaced with stone
- Automatically fixes new chunks as they generate
- Manual fix command for already-generated chunks
- Per-world configuration — only affects worlds you enable it for

## Commands

| Command | Description |
|---|---|
| `/flatbedrock fix <world>` | Enables flat bedrock for the world and fixes all loaded chunks |
| `/flatbedrock tp <world>` | Teleports to the world spawn |

Alias: `/fbr`

## Usage with Multiverse

```
/mv create mina NORMAL
/flatbedrock fix mina
```

## Compatibility

- Spigot / PaperSpigot 1.8.8
- Java 8+

## License

MIT License — see [LICENSE](LICENSE)
