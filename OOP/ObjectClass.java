package OOP;

class student {
    int rollNo = 101;
    String name = "Zeel";

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name;
    }
}

public class ObjectClass {
    public static void main(String[] args) {
        student obj = new student();
        System.out.println(obj);
    }
}