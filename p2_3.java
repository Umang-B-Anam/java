import java.util.Scanner;

class p2_3{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements : ");
        int n = scanner.nextInt(); // n = number of element s in array
        if(n<=0){
            System.out.println("Please enter positive number.");
        }
        else{
            int[] arr = new int[n];
            for(int i=0; i<n; i++){
                System.out.print("arr[" + i + "] : ");
                arr[i] = scanner.nextInt();
            }
            System.out.println("\nArray : ");
            for(int i=0; i <arr.length; i++){
                System.out.print(arr[i] + " ");
            }
            removeDublicate(arr);
        }
    }

    public static void removeDublicate(int[] arr){
        int[] newArr = new int[arr.length];
        newArr[0] = arr[0];
        int ptr=1;
        for(int i=1; i<arr.length; i++){
            int count=0;
            for(int j=0; j<=ptr; j++){
                if(arr[i] == newArr[j]){
                    count++;
                }
            }
            if(count == 0){
                newArr[ptr] = arr[i];
                ptr++;
            }
        }
        System.out.print("\n\nNew array : ");
        for(int i=0; i<ptr; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}