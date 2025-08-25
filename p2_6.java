import java.util.Scanner;

class p2_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string : ");
        String str = scanner.next();
        int v = 0, c = 0; // v = vowels c = consonants
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u' || str.charAt(i) == 'A' || str.charAt(i) == 'E' || str.charAt(i) == 'I'
                    || str.charAt(i) == 'O' || str.charAt(i) == 'U') {
                v++;
            } else {
                c++;
            }
        }
        System.out.println("Number of vowels in " + str + " : " + v + ".");
        System.out.println("Number of consonants in " + str + " : " + c + ".");
    }
}
