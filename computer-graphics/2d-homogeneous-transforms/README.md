# 2D transformations with matrices

Moves, scales, rotates, reflects and shears shapes using 3×3 matrices.

**Built with:** Java, Swing · **Date:** November 2025

![A star after each of six transformations](screenshot.png)

*The black star is the original. Each colour is the result of one more transformation.*

## How it works

- `TransformacionHomogenea.java` builds every matrix by hand: translation, scaling, rotation, reflection and shear, around the origin or around a chosen point.
- Points are written as (x, y, 1), so every transformation, including translation, is one matrix multiplication.
- The last exercise multiplies the six matrices first and applies the result once. It ends in the same place as applying them one by one.

## Run it

```
cd src
javac -encoding UTF-8 actividad6/*.java
java actividad6.Actividad6
```

Four buttons open the exercises. Each draws one new shape per second.

## Main files

`actividad6` (class activity 6) is the package name.

- `Actividad6.java`: the window. Start here
- `TransformacionHomogenea.java`: the matrices. `T` is translation, `S` scaling, `R` rotation, `Ref` reflection and `C` shear; `Inv` marks the inverse
- `PlanoCartesiano.java`: draws the axes and the figures

---

[Back to all subjects](../../README.md)
