import java.util.Scanner;

public class p4_1 {

    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        String[] name = new String[5];
        String[] reverse = new String[5];
        for (int i = 0; i <= name.length - 1; i++) {
            System.out.println("enter name " + (i + 1) + " : ");
            name[i] = sc.next();
        }
        for (int i = 0; i < name.length; i++) {
            reverse[i] = new StringBuilder(name[i]).reverse().toString();
        }
        for (int i = 0; i <= reverse.length - 1; i++) {
            System.out.println("reverse name " + (i + 1) + " : " + reverse[i]);
            if (name[i].equals(reverse[i])) {
                System.out.println(name[i] + " is palindrom string.");
            } else {
                System.out.println(name[i] + " is not palindrom string.");
            }
            System.out.println();
        }

    }
}
