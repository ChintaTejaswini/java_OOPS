class Animal {
    Animal(String name) {
        System.out.println("Animal: " + name);
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
        System.out.println("Dog name: " + name);
    }
}

public class super_constructor {
    public static void main(String[] args) {
        Dog d = new Dog("browny");
    }
}
