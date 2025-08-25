import java.util.Scanner;
import java.util.Arrays;

class p2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of row : ");
        int r = scanner.nextInt(); // r = rows
        System.out.print("Enter number of columns : ");
        int c = scanner.nextInt(); // c = columns
        if (r <= 0 || c <= 0) {
            System.out.println("Please enter positive number for row and column.");
        } else {
            int[][] arr = new int[r][c];
            System.out.print("arr[0][0] : ");
            arr[0][0] = scanner.nextInt();
            int min = arr[0][0];
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    if (i == 0 && j == 0) {
                        continue;
                    } else {
                        System.out.print("arr[" + i + "][" + j + "] : ");
                        arr[i][j] = scanner.nextInt();
                        if (min > arr[i][j]) {
                            min = arr[i][j];
                        }
                    }
                }
            }
            System.out.println("\nArray : ");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.print("\n");
            }

            genericMethod(min, arr);
        }
    }

    public static void genericMethod(int min, int[][] arr) {
        System.out.println("\nMinimum elements : Indices ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == min) {
                    System.out.println("    " + arr[i][j] + " : [" + (i + 1) + "][" + (j + 1) + "]");
                }
            }
        }
    }
}