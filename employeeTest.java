import java.util.Scanner;

class employee {
    String firstName;
    String lastName;
    double monthlySalary;

    employee() {
        firstName = "";
        lastName = "";
        monthlySalary = -1;
    }

    void setfirst(String firstName) {
        this.firstName = firstName;
    }

    void setlast(String lastName) {
        this.lastName = lastName;
    }

    void setsalary(double monthlySalary) {
        if (monthlySalary >= 0) {
            this.monthlySalary = monthlySalary;
        } else {
            this.monthlySalary = 0;
        }
    }

    String getfirst() {
        return firstName;
    }

    String getlast() {
        return lastName;
    }

    double getsalary() {
        return monthlySalary;
    }

}

class employeeTest {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);

        employee e1 = new employee();
        employee e2 = new employee();

        e1.setfirst(sc.next());
        e1.setlast(sc.next());
        e1.setsalary(sc.nextDouble());

        e2.setfirst(sc.next());
        e2.setlast(sc.next());
        e2.setsalary(sc.nextDouble());

        System.out.println("obj-1 yearly salary: " + (e1.getsalary() * 12));
        System.out.println("obj-2 yearly salary: " + (e2.getsalary() * 12));

        e1.setsalary(e1.monthlySalary * 1 + 0.1 * e1.monthlySalary);
        e2.setsalary(e2.monthlySalary * 1 + 0.1 * e2.monthlySalary);

        System.out.println("obj-1 yearly salary: " + (12 * e1.getsalary()));
        System.out.println("obj-2 yearly salary: " + (12 * e2.getsalary()));
    }
}