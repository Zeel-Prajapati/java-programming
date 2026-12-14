package OOP;

class student {
    int rollNo;
    String name;

    student (int r, String n) {
        rollNo = r;
        name = n;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }

    protected void finalize() {
        System.out.println("Object is destroyed");
    }
}

class finalize {
    public static void main(String[] args) {
        student s1 = new student(101, "Zeel");
        s1.display();
        s1 = null;
        System.gc();
        System.runFinalization();
    }
}