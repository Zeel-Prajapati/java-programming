package OOP;

public class ClassObject {
    
    int id = 101;
    String name = "Zeel";

    void display() {
        System.out.println(id);
        System.out.println(name);
    }

    public static void main(String[] args) {
        ClassObject Obj = new ClassObject();
        Obj.display();
    }
}