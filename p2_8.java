import java.util.Scanner;

class p2_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter password : ");
        String pass = scanner.nextLine(); // pass = password
        int validity = checkPassword(pass);
        if (validity == 1) {
            System.out.println("Valid password.");
        } else {
            System.out.println("Invalid passworrd.");
        }
    }
    public static int checkPassword(String pass) {
        if (pass.length() >= 8 && checkCharacter(pass) == 1) {
            return 1;
        } else {
            return 0;
        }
    }
    public static int checkCharacter(String pass) {
        /*
         * is string contains only digit and aplhabets
         * atleast two digits should be there
         */
        int valid = 1;
        int Digit = 0;
        for (int i = 0; i < pass.length(); i++) {
            if ((pass.charAt(i) >= 65 && pass.charAt(i) <= 90) || (pass.charAt(i) >= 97 && pass.charAt(i) <= 122)) {
                continue;
            } else if ((pass.charAt(i) >= '0' && pass.charAt(i) <= '9')) {
                Digit++;
            } else {
                valid--;
                break;
            }
        }
        if (valid == 1 && Digit >= 2) {
            return 1;
        } else {
            return 0;
        }
    }
}
