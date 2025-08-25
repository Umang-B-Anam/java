import java.util.Scanner;

class p2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix = new int[6][6];
        System.out.println("Enter a 6x6 matrix (only 0s and 1s):");
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                matrix[i][j] = sc.nextInt();
            }
            System.err.println();
        }
        System.out.println("Matrix:");
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        boolean valid = true;
        for (int i = 0; i < 6; i++) {
            int count = 0;
            for (int j = 0; j < 6; j++) {
                if (matrix[i][j] == 1) {
                    count++;
                }
            }
            if (count % 2 == 0) {
                System.out.println("Row " + (i + 1) + " does not have an odd number of 1s.");
                valid = false;
            }
        }
        for (int j = 0; j < 6; j++) {
            int count = 0;
            for (int i = 0; i < 6; i++) {
                if (matrix[i][j] == 1) {
                    count++;
                }
            }
            if (count % 2 == 0) {
                System.out.println("Column " + (j + 1) + " does not have an odd number of 1s.");
                valid = false;
            }
        }
        if (valid) {
            System.out.println("Every row and column contains an odd number of 1s.");
        } else {
            System.out.println(" The matrix does not satisfy the condition.");
        }
    }
}
