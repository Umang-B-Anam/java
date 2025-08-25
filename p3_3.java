class p3 {
    int x;
    int y;

    p3() {
        x = 0;
        y = 0;
    }

    p3(int x, int y) {
        this.x = x;
        this.y = y;
    }

    p3(int x) {
        this.x = x;
        this.y = x;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void move(int y, int x) {
        this.x = x;
        this.y = y;
    }

    public void move(int x) {
        this.x = x;
        this.y = x;
    }

    public void display() {
        System.out.println("Current values : X = " + getX() + " and Y = " + getY());
    }
}

class p3_3 {
    public static void main(String[] args) {
        p3 p1 = new p3(1, 2);
        p1.display();
        p3 p2 = new p3(9);
        p2.display();
        p2.move(45, 54);
        p2.display();
        p2.move(100);
        p2.display();
    }
}