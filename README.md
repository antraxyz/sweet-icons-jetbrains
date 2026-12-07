# Sweet Icons by Guiverso

**Sweet Icons by Guiverso** is a JetBrains plugin that brings a Sweet-inspired icon theme to PhpStorm, with additional icons for PHP, Laravel, React, TypeScript and modern web development.

The icon mapping is based on the [Sweet VSCode Icons](https://github.com/EliverLara/sweet-vscode-icons) theme, as stated in [`LICENSE-SWEET-VSCODE-ICONS`](LICENSE-SWEET-VSCODE-ICONS).

## Features

- File icons resolved by full file name, then by extension (longest match first), then by the IDE file type.
- Folder icons for project directories.
- Icon assets provided in regular, `_light` and `_dark` variants.

## Requirements

- PhpStorm 2026.3.1 (the target platform used by the build).
- Java 25 is required to compile and test the project. Gradle itself can run on Java 21, as it does in CI.

## Building

The project uses Gradle with the Kotlin DSL and the IntelliJ Platform Gradle Plugin.

```bash
./gradlew build
```

On Windows, use `gradlew.bat build`.

To launch a sandbox PhpStorm instance with the plugin installed:

```bash
./gradlew runIde
```

To produce the distributable ZIP:

```bash
./gradlew buildPlugin
```

The ZIP is written to `build/distributions/`.

## Project structure

```
.
├── .github/                GitHub Actions workflows
├── gradle/wrapper/         Gradle Wrapper
├── src
│   ├── main
│   │   ├── kotlin/org/guiverso/sweeticons/icons/
│   │   │   ├── SweetFileIconProvider.kt       File icon provider
│   │   │   ├── SweetDirectoryIconProvider.kt  Directory icon provider
│   │   │   └── SweetIconMapping.kt            Icon mapping lookup
│   │   └── resources/
│   │       ├── META-INF/plugin.xml            Plugin manifest
│   │       ├── icons/                         SVG icon assets
│   │       └── mappings/                      Icon theme mapping JSON
│   └── test/
├── build.gradle.kts        Gradle build configuration
├── gradle.properties       Plugin coordinates and build flags
├── settings.gradle.kts     Gradle settings and repositories
├── CHANGELOG.md            Change history
├── LICENSE                 License
└── LICENSE-SWEET-VSCODE-ICONS  License of the upstream icon theme
```

## Plugin configuration

The plugin manifest is [`plugin.xml`](src/main/resources/META-INF/plugin.xml). It declares the plugin `id` (`org.guiverso.sweeticons`), the name, the vendor, and registers the `fileIconProvider` and `iconProvider` extensions.

Plugin coordinates are set in [`gradle.properties`](gradle.properties):

| Property              | Description                                        |
|-----------------------|----------------------------------------------------|
| `group`               | Project group (`org.guiverso.sweeticons`).         |
| `version`             | Current plugin version in SemVer format.           |
| `pluginRepositoryUrl` | Repository URL used by the changelog plugin.       |

## Changelog

All notable changes are recorded in [`CHANGELOG.md`](CHANGELOG.md), following the Keep a Changelog format.

## License

This project is licensed under the terms in [`LICENSE`](LICENSE). The icon theme mapping derived from Sweet VSCode Icons is covered by [`LICENSE-SWEET-VSCODE-ICONS`](LICENSE-SWEET-VSCODE-ICONS).
