package OOP;

class demo {
    void add(int... numbers){
        int sum = 0;
        
        for(int n: numbers) {
            sum = sum + n;
        }
        System.out.println("Addition: " + sum);
    }
}

public class Vararge {
    public static void main(String[] args) {
        demo d = new demo();

        d.add(10, 20);
        d.add(10, 20, 30);
        d.add(10, 20, 30, 40);
        d.add(5);
    }
}