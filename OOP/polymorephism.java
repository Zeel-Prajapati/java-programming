package OOP;

class polymorephism {
    void add (int a, int b) {
        System.out.println("Addition: " + (a + b));
    }
    void add(int a, int b, int c) {
        System.out.println("Addition: " + (a + b+ c));
    }
    public static void main (String args[]) {
        polymorephism Obj = new polymorephism();

        Obj.add(10,20);
        Obj.add(10,20,30);
    }
}