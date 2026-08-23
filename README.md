# Store a Sparse Graph Using CSR Format

## Problem Statement

Write a program to convert an adjacency matrix into a simple Compressed Sparse Row (CSR) representation.

## Requirements

- Accept an adjacency matrix representing a sparse graph.
- Identify all non-zero entries row by row.
- Store the non-zero values and their column indices.
- Create the row pointer array.
- Display the CSR representation.
- Reconstruct the graph information.

## Language

Java

## Algorithm

1. Read the number of rows and columns.
2. Read the adjacency matrix.
3. Traverse the matrix row by row.
4. Store every non-zero value in the values array.
5. Store its column index in the column indices array.
6. Store the starting position of each row in the row pointer array.
7. Display the CSR representation.
8. Use the CSR arrays to reconstruct the graph information.
