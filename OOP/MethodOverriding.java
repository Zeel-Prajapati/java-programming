package OOP;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog Bark");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.sound(); 
    }
} 