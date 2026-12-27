# Godforgeddd

Fabric mod project targeting **Minecraft 1.21.11** and **Java 21**.

> This repository was empty when the build setup was added. The current Java entrypoint is a minimal placeholder that verifies the project structure; it is not the original gameplay implementation.

## Build locally

Install JDK 21 and Gradle 9.5.1, then run from the repository root:

```bash
gradle build
```

The remapped, game-ready mod JAR is produced in:

```
build/libs/godforgeddd-1.0.0.jar
```

A development JAR and sources JAR may also be generated. Use the normal remapped JAR in your Fabric `mods` folder.

## Automatic builds

GitHub Actions runs the build on pushes to `main` / `master`, pull requests, and manual workflow dispatches. Download the JAR from the workflow run's **Artifacts** section.

## Add the actual mod source

- Java source files: `src/main/java/`
- Mod metadata and assets: `src/main/resources/`
- Mixins (when needed): add the mixin configuration and classes, then reference the config in `fabric.mod.json`.

Versions are centralized in `gradle.properties`.
