import java.util.Scanner;

class palindrom {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Plz enter number: ");
        int num = sc.nextInt();
        int reverse = 0, remainder = 0, temp = num;
        while (temp > 0) {
            remainder = temp % 10;
            reverse = reverse * 10 + remainder;
            temp /= 10;
        }
        System.out.println(reverse);

        sc.close();
    }
}