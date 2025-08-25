import java.util.Scanner;
class p1_10
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		double a= sc.nextDouble();
		double b= sc.nextDouble();
		double c= sc.nextDouble();
		double s=((a+b+c)/2);
		System.out.println("area of a triangle : "+Math.sqrt(s*(s-a)*(s-b)*(s-c)));
		sc.close();
		
	}
}