package OOP;

class student {
    static String collageName = "Harivandana Collage";

    int rollNo;
    String name;

    void display() {

    System.out.println("Roll No: " + rollNo);
    System.out.println("Name : " + name);
    System.out.println("Collage Name: " + collageName);
    System.out.println();

    }
}

class staticMember {

    public static void main(String args[]) {
        student Obj1 = new student();

        Obj1.rollNo = 101;
        Obj1.name = "Mohit";

        student Obj2 = new student();

        Obj2.rollNo = 102;
        Obj2.name = "Rahul";

        Obj1.display();
        Obj2.display();
    }
}