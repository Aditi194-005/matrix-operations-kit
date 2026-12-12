# Matrix Calculator (Java)

A console program that reads two matrices, then offers add, subtract,
multiply and transpose from a menu. Before each operation it checks that
the sizes are compatible. The result is printed as a grid.

## Files

- `MatrixOperations.java` — the whole program.

## How to run

You need Java 8 or newer.

```
javac MatrixOperations.java
java MatrixOperations
```

## How to use it

1. Enter the rows and columns of matrix A, then its values, row by row.
2. Enter the rows and columns of matrix B, then its values, row by row.
3. Type a menu number and press Enter.

```
--- Menu ---
1. Add       (A + B)
2. Subtract  (A - B)
3. Multiply  (A * B)
4. Transpose
0. Exit
```

For transpose, the program asks which matrix to use: 1 for A, 2 for B.
The menu repeats until you type 0.

## Size rules

| Operation | Rule | If the rule fails |
|-----------|------|-------------------|
| Add | A and B have the same size | Prints both sizes, no result |
| Subtract | A and B have the same size | Prints both sizes, no result |
| Multiply | Columns of A = rows of B | Prints both numbers, no result |
| Transpose | No rule | Always works |

## Example

Matrix A is 2x2: 1 2 / 3 4. Matrix B is 2x2: 5 6 / 7 8.

```
A + B =
    6    8
   10   12

A - B =
   -4   -4
   -4   -4

A * B =
   19   22
   43   50

Transpose of A =
    1    3
    2    4
```

## Bad input

- A size of 0 or less is rejected. The program asks again.
- Text typed where a number is expected is skipped. The program asks again.
- A menu number that is not 0 to 4 prints an error. The menu shows again.

## How the code is arranged

- `main` reads both matrices, shows the menu, checks sizes and prints results.
- `readMatrix` reads the size and all values of one matrix.
- `readInt` reads one whole number and repeats until the input is valid.
- `add`, `subtract` and `multiply` each build and return a new 2D array.
- `transpose` copies value `[i][j]` to `[j][i]`, so the size swaps.
- `printGrid` prints each value in a column of width 5.

All values are whole numbers (`int`). Results that are too large to fit in an
`int` will be wrong, because Java wraps the value.
