import java.util.Scanner;

class p2_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string : ");
        String str1 = scanner.next();
        System.out.print("Enter second string : ");
        String str2 = scanner.next();
        int length = str1.compareTo(str2);
        if (length <= 0) {
            System.out.print("Largest common prefix of " + str1 + " and " + str2 + " : ");
            for (int i = 0; i < str1.length(); i++) {
                if (str1.charAt(i) == str2.charAt(i)) {
                    System.out.print(str1.charAt(i));
                } else {
                    break;
                }
            }
        } else {
            System.out.print("Largest common prefix of " + str1 + " and " + str2 + " : ");
            for (int i = 0; i < str2.length(); i++) {
                if (str1.charAt(i) == str2.charAt(i)) {
                    System.out.print(str2.charAt(i));
                } else {
                    break;
                }
            }
        }
    }
}
