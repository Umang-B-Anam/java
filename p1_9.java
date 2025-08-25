import java.util.Scanner;
class p1_9 {
	public static void main(String a[]) {
		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		if (n > 99999 || n < 10000) {
			System.out.println("error");
		} else {
			System.out.println(n + 11111);
		}
		sc.close();
	}
}