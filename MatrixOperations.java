import java.util.Scanner;

public class MatrixOperations {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Matrix Calculator ===");
        System.out.println("\nMatrix A");
        int[][] a = readMatrix("A");
        System.out.println("\nMatrix B");
        int[][] b = readMatrix("B");

        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add       (A + B)");
            System.out.println("2. Subtract  (A - B)");
            System.out.println("3. Multiply  (A * B)");
            System.out.println("4. Transpose");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");
            choice = readInt();

            if (choice == 1) {
                if (a.length == b.length && a[0].length == b[0].length) {
                    System.out.println("\nA + B =");
                    printGrid(add(a, b));
                } else {
                    System.out.println("Cannot add: both matrices must have the same size.");
                    System.out.println("A is " + a.length + "x" + a[0].length
                            + ", B is " + b.length + "x" + b[0].length + ".");
                }
            } else if (choice == 2) {
                if (a.length == b.length && a[0].length == b[0].length) {
                    System.out.println("\nA - B =");
                    printGrid(subtract(a, b));
                } else {
                    System.out.println("Cannot subtract: both matrices must have the same size.");
                    System.out.println("A is " + a.length + "x" + a[0].length
                            + ", B is " + b.length + "x" + b[0].length + ".");
                }
            } else if (choice == 3) {
                if (a[0].length == b.length) {
                    System.out.println("\nA * B =");
                    printGrid(multiply(a, b));
                } else {
                    System.out.println("Cannot multiply: columns of A (" + a[0].length
                            + ") must equal rows of B (" + b.length + ").");
                }
            } else if (choice == 4) {
                System.out.print("Transpose which matrix? 1 = A, 2 = B: ");
                int pick = readInt();
                if (pick == 1) {
                    System.out.println("\nTranspose of A =");
                    printGrid(transpose(a));
                } else if (pick == 2) {
                    System.out.println("\nTranspose of B =");
                    printGrid(transpose(b));
                } else {
                    System.out.println("Invalid choice. Enter 1 or 2.");
                }
            } else if (choice == 0) {
                System.out.println("Goodbye.");
            } else {
                System.out.println("Invalid choice. Enter 0 to 4.");
            }
        } while (choice != 0);
    }

    // Reads the size and the values of one matrix.
    static int[][] readMatrix(String name) {
        int rows;
        do {
            System.out.print("Enter " + name + " rows: ");
            rows = readInt();
        } while (rows < 1);

        int cols;
        do {
            System.out.print("Enter " + name + " columns: ");
            cols = readInt();
        } while (cols < 1);

        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter value [" + i + "][" + j + "]: ");
                m[i][j] = readInt();
            }
        }
        return m;
    }

    // Reads one whole number. Repeats until the input is valid.
    static int readInt() {
        while (!in.hasNextInt()) {
            in.next();
            System.out.print("Not a whole number. Try again: ");
        }
        return in.nextInt();
    }

    static int[][] add(int[][] a, int[][] b) {
        int[][] r = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                r[i][j] = a[i][j] + b[i][j];
            }
        }
        return r;
    }

    static int[][] subtract(int[][] a, int[][] b) {
        int[][] r = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                r[i][j] = a[i][j] - b[i][j];
            }
        }
        return r;
    }

    static int[][] multiply(int[][] a, int[][] b) {
        int[][] r = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                int sum = 0;
                for (int k = 0; k < a[0].length; k++) {
                    sum = sum + a[i][k] * b[k][j];
                }
                r[i][j] = sum;
            }
        }
        return r;
    }

    static int[][] transpose(int[][] m) {
        int[][] r = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                r[j][i] = m[i][j];
            }
        }
        return r;
    }

    // Prints the matrix as a grid, with each value in a column of width 5.
    static void printGrid(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.printf("%5d", m[i][j]);
            }
            System.out.println();
        }
    }
}
