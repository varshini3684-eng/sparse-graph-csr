import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter the adjacency matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        ArrayList<Integer> values = new ArrayList<>();
        ArrayList<Integer> columnIndices = new ArrayList<>();
        ArrayList<Integer> rowPointer = new ArrayList<>();

        rowPointer.add(0);

        // Convert matrix to CSR
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {

                if (matrix[i][j] != 0) {
                    values.add(matrix[i][j]);
                    columnIndices.add(j);
                }
            }

            rowPointer.add(values.size());
        }

        // Display CSR representation
        System.out.println("\nCSR Representation:");

        System.out.println("Values: " + values);
        System.out.println("Column Indices: " + columnIndices);
        System.out.println("Row Pointer: " + rowPointer);

        // Reconstruct graph information
        System.out.println("\nReconstructed Graph Information:");

        for (int i = 0; i < rows; i++) {

            System.out.print("Row " + i + ": ");

            int start = rowPointer.get(i);
            int end = rowPointer.get(i + 1);

            for (int k = start; k < end; k++) {

                int column = columnIndices.get(k);
                int value = values.get(k);

                System.out.print("(" + column + ", " + value + ") ");
            }

            System.out.println();
        }

        sc.close();
    }
}
