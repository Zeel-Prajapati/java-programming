package OOP;

class calculation {
    void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }
    void add(int a, int b, int c) {
        System.out.println("Addition: " + (a +  b + c));
    }
    void add(double a, double b) {
        System.out.println("Addition: " + (a + b));
    }
}

public class MethodOverloading {
    public static void main(String[] args) {
        calculation ans = new calculation();

        ans.add(10, 20);
        ans.add(10, 20, 30);
        ans.add(5.5, 6.3);
    }
}