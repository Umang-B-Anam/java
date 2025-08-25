import java.util.Scanner;

class p2_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] array1 = new int[3][3];
        int[][] array2 = new int[3][3];
        int[][] array3 = { { 0, 0, 0 }, { 0, 0, 0 }, { 0, 0, 0 } };
        System.out.println("Array 1 : ");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                System.out.print("arr[" + i + "][" + j + "] : ");
                array1[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Array 2 : ");
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                System.out.print("arr[" + i + "][" + j + "] : ");
                array2[i][j] = scanner.nextInt();
            }
        }
        System.out.println("Enter '+' for addition.");
        System.out.println("Enter '-' for substraction.");
        System.out.println("Enter '*' for multiplication.");
        char choice = scanner.next().charAt(0);
        switch (choice) {
            case '+':
                addition(array1, array2, array3);
                break;
            case '-':
                substraction(array1, array2, array3);
                break;
            case '*':
                multiplication(array1, array2, array3);
                break;
            default:
                break;
        }
    }

    public static void addition(int[][] array1, int[][] array2, int[][] array3) {
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                array3[i][j] = array1[i][j] + array2[i][j];
            }
        }
        System.out.println("Addition : ");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                System.out.print(array3[i][j] + " ");
            }
            System.out.print("\n");
        }
    }

    public static void substraction(int[][] array1, int[][] array2, int[][] array3) {
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                array3[i][j] = array1[i][j] - array2[i][j];
            }
        }
        System.out.println("Substraction : ");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                System.out.print(array3[i][j] + " ");
            }
            System.out.print("\n");
        }
    }

    public static void multiplication(int[][] array1, int[][] array2, int[][] array3) {
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                for (int k = 0; k < array1.length; k++) {
                    array3[i][j] = array3[i][j] + (array1[i][k] * array2[k][j]);
                }
            }
        }
        System.out.println("Multiplication : ");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                System.out.print(array3[i][j] + " ");
            }
            System.out.print("\n");
        }
    }
}