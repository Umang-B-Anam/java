import java.util.Scanner;

public class p1_8{
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the value of n");
    int n = sc.nextInt();
    if (n >= 100) {
      System.out.println("total note of 100 : " + n / 100);
      n %= 100;
    }
    if (n >= 50) {
      System.out.println("total note of 50 : " + n / 50);
      n %= 50;
    }
    if (n >= 10) {
      System.out.println("total note of 10 : " + n / 10);
      n %= 10;
    }
    if (n >= 5) {
      System.out.println("total note of 5 : " + n / 5);
      n %= 5;
    }
    if (n >= 2) {
      System.out.println("total note of 2 : " + n / 2);
      n %= 2;
    }
    if (n == 1) {
      System.out.println("total note of 1 : " + n);
    }
    sc.close();
  }
 
}