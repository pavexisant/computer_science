# Fractal tree

A tree drawn by a function that calls itself.

**Built with:** Java, Swing · **Date:** November 2025

![Fractal tree](screenshot.png)

## How it works

Each branch ends in two new ones, 70% as long and turned 45° to each side. The function stops after 7 levels or when a branch is too short to see. Changing `angulo` and `r` at the top of the file gives very different trees. [These slides](../../teaching-materials/fractal-tree-slides) explain the formulas behind it.

## Run it

```
javac -encoding UTF-8 FractalArbol.java
java FractalArbol
```

---

[Back to all subjects](../../README.md)
