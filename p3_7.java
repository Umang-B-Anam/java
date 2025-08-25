import java.util.Scanner;

class p3_7 {
    int accountId;
    String name;
    double balance;

    void setData(int accountId, String name, double balance) {
        this.accountId = accountId;
        this.name = name;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }

    static void search(p3_7[] accounts, int id) {
        for (p3_7 acc : accounts) {
            if (acc.accountId == id) {
                System.out.println("Account found:");
                acc.display();
                return;
            }
        }
        System.out.println("Account not found.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        p3_7[] accounts = new p3_7[5];

        for (int i = 0; i < 5; i++) {
            accounts[i] = new p3_7();
            System.out.print("Enter Account ID, Name, and Balance: ");
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            double balance = sc.nextDouble();
            accounts[i].setData(id, name, balance);
        }

        System.out.print("Enter Account ID to search: ");
        int searchId = sc.nextInt();
        search(accounts, searchId);

        sc.close();
    }
}
