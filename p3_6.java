import java.util.Scanner;

class p3_6 {
    int x, y;

    p3_6() {
        x = 5;
        y = 5;
    }

    p3_6(int x, int y) {
        this.x = x;
        this.y = y;
    }

    p3_6(p3_6 p) {
        this.x = p.x;
        this.y = p.y;
    }

    void display() {
        System.out.println("Point: (" + x + ", " + y + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        p3_6 p1 = new p3_6();

        System.out.print("Enter x and y: ");
        p3_6 p2 = new p3_6(sc.nextInt(), sc.nextInt());

        p3_6 p3 = new p3_6(p2);
        p1.display();
        p2.display();
        p3.display();

        sc.close();
    }
}
