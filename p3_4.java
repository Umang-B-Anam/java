import java.util.Scanner;

class Employee {
    private String name;
    private double salary;

    public void getData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        name = scanner.nextLine();
        System.out.print("Enter Employee Salary: ");
        salary = scanner.nextDouble();
    }

    public void putData() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.getData();
        emp.putData();
    }
}
