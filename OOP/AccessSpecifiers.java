package OOP;

class student {
    public int a = 10;
    protected int b = 20;
    private int c = 30;
    int d = 40;
    
    void display() {
        System.out.println("Public: " + a);
        System.out.println("Protected: " + b);
        System.out.println("Privet: " + c);
        System.out.println("Default: " + d);
    }
}

public class AccessSpecifiers {
    public static void main(String[] args) {
        student obj = new student();
        obj.display();
    }
}
