import java.util.Scanner;
/* USE OF EXTENDS KEYWORD */
class Animal {
    String name;
    void eat() {
        System.out.println(name + " is eating!!");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println(name + " is barking!!");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println(name + " is sleeping and purring..");
    }
}

public class single {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dog d = new Dog();
        Cat c = new Cat();
        d.name = sc.nextLine();
        c.name = sc.nextLine();
        d.eat();
        d.bark();
        c.eat();
        c.meow();
        sc.close();
    }
}
