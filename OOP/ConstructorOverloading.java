package OOP;

class student {
    
    int rollNo;
    String name;

    student() {
        rollNo = 101;
        name = "Amit"; 
    }

    student(int r) {
        rollNo = r;
        name = "Rahul";
    }

    student(int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("==================");
    }

}
public class ConstructorOverloading {
    public static void main(String[] args) {
        student s1 = new student();
        student s2 = new student(102);
        student s3 = new student(103, "Mehul");

        s1.display();
        s2.display();
        s3.display();
    }
}