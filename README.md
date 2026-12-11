# 1001Visual — Fabric 1.21.4

Client-side PvP visual mod starter project. Java 21, Fabric Loader, Fabric API.

## Included in this starter
- White/minimal HUD with mod label and FPS.
- Target HUD for the entity currently under the crosshair.
- Local hit particle effect when the client attacks an entity.
- Right Shift menu with toggles for all requested modules.

## Important implementation status
The Tracers, Chams and Motion Blur switches are currently UI/configuration stubs.
They do **not** render an effect yet. They need dedicated rendering work:
- Tracers: world-render event + camera-relative line rendering.
- Chams: entity-renderer mixin and controlled depth/render-state handling.
- Motion Blur: post-processing shader pipeline compatible with Minecraft 1.21.4.

The menu labels explicitly mark these as pending so they are not mistaken for working features. HUD, Target HUD and hit particles are implemented in this starter.

## Build
1. Install JDK 21.
2. Open this folder in IntelliJ IDEA (or use Gradle).
3. Run `gradle wrapper` once if wrapper files are not present.
4. Build with `./gradlew build` (Windows: `gradlew.bat build`).
5. The mod jar will be in `build/libs/`.

## Install
Copy the built `1001visual-1.0.0.jar` into `.minecraft/mods/`.
Install Fabric Loader for Minecraft 1.21.4 and a matching Fabric API release.

## Controls
- Right Shift: open/close the module menu.
