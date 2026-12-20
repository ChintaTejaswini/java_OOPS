
// 1. dynamic method overriding
class Animal {
    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows!");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Animal a = new Cat(); // reference type animal, obj type cat
        a.sound();    // prints "Cat meows!"
    }
}
