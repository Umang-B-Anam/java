import java.util.Scanner;

class p2_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elemens of array : ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Please enter positive number.");
        } else {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("arr[" + i + "] : ");
                arr[i] = scanner.nextInt();
            }
            sortArray(arr);
        }
    }

    public static void sortArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[i]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Sorted Array : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
