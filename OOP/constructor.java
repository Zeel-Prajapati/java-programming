package OOP;

class student {

    int rollNo;
    String name;

    student() {
        rollNo = 101;
        name = "Zeel";
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}

class constructor {
    public static void main (String[] args) {
        student s1 = new student();
        s1.display();
    }
}