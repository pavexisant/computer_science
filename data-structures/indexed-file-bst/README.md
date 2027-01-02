# File records indexed by a binary search tree

Wine records stored in a binary file, found through an index in memory.

**Built with:** Java · **Date:** November–December 2024

## How it works

- Records are written to `Vinos.dat` with `RandomAccessFile`, each one starting at a multiple of 80 bytes.
- A binary search tree in memory stores each key with the position of its record.
- To find a wine, the program looks the key up in the tree and jumps straight to that position. It never reads the whole file.
- When the program starts, it rebuilds the tree from the file, so the data survives between runs.

This is a small version of what a database index does.

## Run it

```
cd src
javac -encoding UTF-8 src/*.java
java src.PruebaAdmonArchivoVinos
```

The menu adds a wine, finds one by key, or lists all of them.

## Main files

- `PruebaAdmonArchivoVinos.java`: the menu. Start here
- `AdmonArchivoVinos.java`: reads and writes the file (`Admon` is short for administration)
- `TdaABB.java`, `Nodo.java`: the binary search tree and its nodes
- `Indice.java`: one index entry, with a key and the position of its record
- `Vino.java`: one wine

---

[Back to all subjects](../../README.md)
