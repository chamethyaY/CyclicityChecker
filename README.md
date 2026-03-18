#  Directed Graph Acyclicity Checker

This project implements an algorithm to determine whether a **directed graph is acyclic** (contains no cycles). It was developed as part of an Algorithms coursework.

---

##  Overview

A directed graph contains a **cycle** if a path exists that starts and ends at the same node.

This program:

* Checks if a graph is **acyclic**
* Detects and outputs a **cycle** if one exists

---

##  Approach

The solution uses:

* **Adjacency List** → to represent the graph efficiently
* **Reverse Map** → to track incoming edges
* **Depth First Search (DFS)** → to detect cycles

###  Cycle Detection Logic

* Traverse nodes using DFS
* Keep track of visited nodes and recursion stack
* If a node is revisited in the current path → **cycle detected**

---

##  Input Format

The input file should contain edges (one per line):

```
1 2
3 1
2 5
```

This represents:

* 1 → 2
* 3 → 1
* 2 → 5

---

## Output

###  Acyclic Graph

```
Graph is acyclic
```

###  Cyclic Graph

```
Graph contains a cycle
Cycle found: 2 → 5 → 3 → 2
```

---

##  Features

* Efficient graph representation
* DFS-based cycle detection
* Outputs actual cycle path
* File-based input handling

---

##  Complexity

* **Time Complexity:** O(V + E)
* **Space Complexity:** O(V + E)

Where:

* V = vertices
* E = edges

---

##  How to Run

```bash
git clone <your-repo-link>
cd <repo-name>
```

Compile and run:

```bash
javac Main.java
java Main input.txt
```

---

##  Author

* Your Name
* BSc Computer Science

---

##  Note

This project demonstrates understanding of graph algorithms, data structures, and efficient problem solving using DFS.
