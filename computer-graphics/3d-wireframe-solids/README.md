# 3D wireframe solids

Ten solids built from vertices and faces, and drawn in perspective.

**Built with:** Java, Swing · **Date:** November 2025

![The ten solids](screenshot.png)

## How it works

- `Figuras3D.java` calculates the vertices and faces of each solid. One pyramid function gives the tetrahedron, the pyramids and the cone, by changing the number of sides. One prism function gives the prisms and the cylinder.
- To draw a point, the program divides by its distance to the viewer, so far edges look smaller. It uses plain Java 2D and no 3D library.

## Run it

```
cd src
javac -encoding UTF-8 practica12/*.java
java practica12.Practica12
```

`>>` shows the next solid, and `Todos` draws them all together.

## Main files

`practica12` (class exercise 12) is the package name.

- `Practica12.java`: the window and its buttons. Start here
- `Figuras3D.java`: calculates each solid
- `PlanoCartesiano.java`: rotates, projects and draws the solid
- `Malla.java`, `Cara.java`, `Vertice.java`: the mesh, its faces and its vertices

---

[Back to all subjects](../../README.md)
