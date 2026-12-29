# Computer science coursework

Projects from my Computer Systems Engineering degree at Instituto Tecnológico de Ciudad Guzmán, Mexico, sorted by subject. Each folder explains what the project does and how to run it.

## Start here

![Ten 3D solids drawn by the wireframe project](computer-graphics/3d-wireframe-solids/screenshot.png)

- [3D wireframe solids](computer-graphics/3d-wireframe-solids): perspective drawing without a 3D library
- [File records indexed by a tree](data-structures/indexed-file-bst): a small version of a database index
- [Veterinary clinic database](databases/veterinary-clinic-schema): 32 related tables, with sample data
- [Radix sort, step by step](teaching-materials/radix-sort-slides): slides that teach the algorithm

## Featured: Gastremi

![Editing a recipe in Gastremi](java-gui-and-threads/gastremi/screenshot.png)

[Gastremi](java-gui-and-threads/gastremi) is a desktop app to build recipes with real foods and find out whether a person eats what their body needs. It joins Java, a web API, a database and R in one program:

- **API calls:** searches foods in USDA FoodData Central, page by page, and reads the JSON answers.
- **Mapping:** groups 15 USDA categories in English into five food groups in Spanish, and turns each JSON result into a Java object.
- **Database:** stores recipes, ingredients and quantities in SQLite, with a search that combines filters.
- **R from Java:** sends the person's data to an R script that calculates their daily energy and nutrients, and gets the results back.
- **Charts:** R draws what was eaten next to what is recommended with ggplot2, and the app shows it in a window.

**Built with:** Java 22, Swing, SQLite, R. [See how it works](java-gui-and-threads/gastremi#how-it-works).

## How this repository is organized

- Each folder is a subject, and each folder inside it is one project. `numerical-methods` is the exception: its programs are directly in the folder.
- Every project has a `README.md` with what it does, how to run it and what its files are. Read that first.
- Projects in `ai-assisted` were coded mostly with AI tools.
- `teaching-materials` has slides, not programs.

Folder names are in English. Most names in the code are in Spanish, and these appear often:

| Name | Meaning |
|---|---|
| `Tda...` | Abstract data type: the class with the data structure |
| `Pila`, `Cola`, `Lista`, `ABB`, `Nodo` | Stack, queue, list, binary search tree, node |
| `VentanaPrincipal` | Main window |
| `Prueba...` | The program that uses the class and has the `main` method |
| `PlanoCartesiano` | The panel that draws the axes and figures |
| `Hilo` | Thread |
| `Practica`, `Actividad` | Class exercise, with its number |
| `U2`, `P6` | Unit 2, exercise 6 of a course |
| `src/src` | The source folder, with a Java package inside that is also named `src` |

## Subjects

### Data structures

Semester 3 (Aug–Dec 2024)

| Project | What it is | Built with |
|---|---|---|
| [Media catalog with stacks](./data-structures/stacks-media-catalog) | Desktop app that keeps books, movies and video games in three separate stacks. | Java, Swing |
| [Clinic waiting room with a circular queue](./data-structures/circular-queue-clinic) | Animated waiting room where patients arrive, sit down and are called in order. | Java, Swing |
| [Wine catalog with a doubly linked list](./data-structures/doubly-linked-list-wine-catalog) | Desktop app to add, find, edit, delete and list wines. | Java, Swing |
| [Binary search tree](./data-structures/binary-search-tree) | Console program to insert, find, delete and list integers in a binary search tree. | Java |
| [File records indexed by a binary search tree](./data-structures/indexed-file-bst) | Wine records stored in a binary file, found through an index in memory. | Java |
| [Radix sort and tournament sort](./data-structures/sorting) | Two sorting algorithms written from scratch. | Java |

### Numerical methods

Semester 4 (Jan–Jun 2025)

| Project | What it is | Built with |
|---|---|---|
| [Numerical methods](./numerical-methods) | Console programs that solve equations and estimate derivatives. | Java |

### Java GUI and threads

Semester 4 (Jan–Jun 2025)

| Project | What it is | Built with |
|---|---|---|
| [Gastremi: recipes and nutrition](./java-gui-and-threads/gastremi) | Desktop app that finds foods through a web API, saves recipes in SQLite and uses R to calculate and chart nutrition. | Java 22, Swing, SQLite, R |
| [Craps](./java-gui-and-threads/craps-game) | Dice game where a thread animates the roll. | Java, Swing |
| [Animated scene](./java-gui-and-threads/animated-story) | A landscape with moving clouds that can be started, stopped and continued. | Java, Swing |
| [Several threads, one window](./java-gui-and-threads/multi-thread-window) | Five threads that update the same window at the same time. | Java, Swing |

### Computer graphics

Semester 5 (Aug–Dec 2025)

| Project | What it is | Built with |
|---|---|---|
| [2D transformations with matrices](./computer-graphics/2d-homogeneous-transforms) | Moves, scales, rotates, reflects and shears shapes using 3×3 matrices. | Java, Swing |
| [3D wireframe solids](./computer-graphics/3d-wireframe-solids) | Ten solids built from vertices and faces, and drawn in perspective. | Java, Swing |
| [Image filters with convolution](./computer-graphics/image-convolution) | Applies 3×3 filters to a picture: blur, emboss and edge detection. | Java, Java 2D |
| [Polygon filling](./computer-graphics/polygon-fill) | Three ways to fill a shape, drawn step by step. | Python, pygame |
| [Shading, lighting and shadows](./computer-graphics/shading-models) | Spheres lit pixel by pixel with NumPy, to compare how each model looks. | Python, NumPy, Matplotlib |
| [Fractal tree](./computer-graphics/fractal-canopy) | A tree drawn by a function that calls itself. | Java, Swing |

### Operating systems

Semester 5 (Aug–Dec 2025)

| Project | What it is | Built with |
|---|---|---|
| [CPU scheduler simulator](./operating-systems/cpu-scheduler-simulator) | Compares four ways to decide which process runs next. | Python |

### Databases

Semesters 5 and 6 (2025–2026)

| Project | What it is | Built with |
|---|---|---|
| [Veterinary clinic database](./databases/veterinary-clinic-schema) | Database design for a clinic with several branches. | SQL Server, DBML |
| [SQL Server queries](./databases/sql-server-queries) | Class exercises with dates, text patterns and joins. | T-SQL |

### Networking

Semester 7 (Aug–Dec 2026)

| Project | What it is | Built with |
|---|---|---|
| [Routing and VLAN labs](./networking/routing-labs) | Two finished VLAN networks, and five router networks to practise on. | Cisco Packet Tracer |

### Teaching materials

Presentations I made to explain a topic, in Spanish. The [page replacement](./ai-assisted/page-replacement-simulator) and [CPU scheduler](./ai-assisted/cpu-scheduler-window) simulators also help to learn those topics.

| Presentation | What it explains | Format |
|---|---|---|
| [Radix sort, step by step](./teaching-materials/radix-sort-slides) | How to sort numbers digit by digit, without comparing them. | PDF, 50 slides |
| [Why use databases, and how to normalize them](./teaching-materials/database-normalization-slides) | What databases are for, and the normal forms from 1NF to 5NF. | PDF, 12 slides |
| [The fractal tree](./teaching-materials/fractal-tree-slides) | What a canopy tree is, and how to draw one with a recursive function. | PDF, 20 slides |

### AI-assisted projects

Projects coded mostly with the help of AI tools, kept apart from the rest.

| Project | What it is | Built with |
|---|---|---|
| [Page replacement simulator](./ai-assisted/page-replacement-simulator) | Shows which page leaves memory at each step, and compares three algorithms. | Python, Tkinter, pandas, Matplotlib |
| [Snake in 8086 assembly](./ai-assisted/snake) | The classic game, using only 8086 instructions. | 8086 assembly (EMU8086) |
| [Traffic intersection simulator](./ai-assisted/traffic-intersection-simulator) | Cars, traffic lights and queues at a four-way crossing. | Java 17, Swing, Maven |
| [CPU scheduler with a window](./ai-assisted/cpu-scheduler-window) | Runs four scheduling algorithms step by step and draws their Gantt chart. | Python, Tkinter, Matplotlib |

## About the code

- The code, its comments and its screens are in Spanish. The explanations are in English.
- The dates are when each project was made, not when it was uploaded here.
- Some projects were handed in as team assignments, so classmates' names appear in their "About" windows.
- Known issues are listed in the README of each project.
