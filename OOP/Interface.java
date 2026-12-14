package OOP;

interface Printable {
    void print();
}

class report implements Printable {
    public void print() {
        System.out.println("Printing Report...");
    }
}

public class Interface {
    public static void main(String[] args) {
        report obj = new report();
        obj.print();
    }
}
