# ReallyWorld KeyFinder

Fabric client mod project scaffold for Minecraft Java 1.21.11.

## Build on GitHub

1. Upload all files from this project to your GitHub repository, keeping the folder structure.
2. Open the **Actions** tab.
3. If GitHub asks to enable Actions, enable them.
4. Run **Build mod** using **Run workflow**, or push a commit.
5. Open the completed workflow run and download the `ReallyWorld-KeyFinder` artifact.

## Current status

This is a **buildable starter scaffold**, not the finished item-finder yet. It currently only confirms that the client mod loads.

Planned features:
- configurable search names / item IDs;
- green marker and distance display for matching chest minecarts;
- K key toggle.

Important limitation: a client-only mod can inspect only inventory contents synchronized to the client by the server (for example, an inventory after it is legitimately opened). It cannot discover contents hidden inside unopened server-side containers. This project does not bypass server protections or anti-cheat.

## Target

- Minecraft Java 1.21.11
- Fabric Loader 0.18.1
- Fabric API 0.141.1+1.21.11
- Java 21
