# Data Structures

This project contains implementations of various data structures in Java.

## Modules

- **BST** - Binary search tree
- **AVLTree** - Self-balancing binary search tree
- **BPlusTree** - B+ tree implementation
- **BTrees** - B-tree data structure
- **Graphs** - Graph algorithms and implementations

## Running Individual Modules

Each data structure module can be run independently from its own Java class that contains a `main` method.

### In IntelliJ IDEA

1. Open the module or source file you want to run (AVLTree, BPlusTree, BTree, BST etc.)
2. Find the class that contains `public static void main(String[] args)`
3. Click the green **Run** button next to the `main` method or the class name
4. IntelliJ will compile and run that module directly

### From the Command Line

Navigate to the folder containing the Java file, then compile and run it.

For example, for AVLTree:
```bash
cd AVLTree/src
java AVLTree.java
```