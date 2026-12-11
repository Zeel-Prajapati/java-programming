package OOP;

class student {
    int rollNo;
    String name;

    // Instance Inilization Block
    {
        rollNo = 101;
        name = "Zeel";

        System.out.println("IIB is execute");
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}

public class iib {
    public static void main (String[] args) {
        student obj = new student();

        obj.display();
    }
}