import java.util.Scanner;

class Time {
    int hours, minutes;

    public void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hours: ");
        hours = sc.nextInt();
        System.out.print("Enter minutes: ");
        minutes = sc.nextInt();
    }

    public void putData() {
        System.out.println("Time: " + hours + " hours " + minutes + " minutes");
    }

    public void sum(Time t1, Time t2) {
        minutes = t1.minutes + t2.minutes;
        hours = t1.hours + t2.hours + (minutes / 60);
        minutes %= 60;
    }

    public static void main(String[] args) {
        Time t1 = new Time(), t2 = new Time(), t3 = new Time();
        t1.getData();
        t2.getData();
        t3.sum(t1, t2);
        t3.putData();
    }
}
