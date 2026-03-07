# Jaikin

A small Java Swing demo that draws and animates Chaikin curve smoothing from user-provided control points.

## What it is

This project provides an interactive viewer where you click to add control points and press Enter to run Chaikin smoothing iterations. It uses Java Swing and simple drawing helpers.

## Files

- Main.java — application entry that opens the window
- chaikin/Chaikin.java — Chaikin smoothing implementation
- chaikin/Draw.java — simple drawing helpers
- chaikin/Panel.java — interactive panel (mouse/keyboard handlers and rendering)

## Requirements

- Java JDK 8 or newer

## Build

From the project root run:

```bash
javac -d out Main.java chaikin/*.java
```

## Run

```bash
java -cp out Main
```

## Controls

- Click: add control points
- Enter: start animation / smoothing
- C: clear all points
- Esc: exit
- Hover: shows preview of the next segment while placing points

## Notes

- The panel default size is 800×600.
- Chaikin smoothing iterations are implemented in `chaikin/Chaikin.java`.

If you want, I can also add a build script, package this as a runnable JAR, or commit the README for you.
