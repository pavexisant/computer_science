# Numerical methods

Console programs that solve equations and estimate derivatives.

**Built with:** Java · **Date:** February–May 2025

## Programs

| File | What it does |
|---|---|
| `GaussJordan10.java` | Solves a system of 10 linear equations with Gauss-Jordan elimination |
| `U2BisecPrograma.java` | Finds a root of a polynomial of up to degree 5 by bisection, with a choice of stopping rules |
| `SwDerivada.java` | First and second derivatives of evenly spaced data, using forward, central and backward differences |
| `SwDesigualmenteEspaciados.java` | First derivative of unevenly spaced data, at the two points closest to a given x |

In the file names, `U2` means unit 2 of the course and `10` is the number of equations.

## Run it

```
javac -encoding UTF-8 GaussJordan10.java
java GaussJordan10
```

The other three work the same way and ask for their data. Bisection on x² − 2 between 0 and 2, with 20 iterations, gives 1.414213.

## Limits

`GaussJordan10` does not swap rows, so it fails if a pivot is zero.

---

[Back to all subjects](../README.md)
