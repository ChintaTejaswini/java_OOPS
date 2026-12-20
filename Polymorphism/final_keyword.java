/*
FINAL keyword - non-access modifier, it adds a restriction: something cannot be changed once fixed

1. final with data members (Var)
- used for declaring constant values 
- once declared they cant be reassigned else causes compile time error

2. final with member fns (methods)
- final methods cant be overriden by any sub class
- they can still be inherited but overriding is only blocked

3. final with classes
- final classes cant have subclasses
- used for security purposes
*/

class num {
    final int mul(int a, int c) { // final methods can't be overridden with the SAME parameters
        return a * c; 
    }
}

final class nuc {
    void show() { // Wrapped inside a method
        System.out.println("This can't be extended else causes compilation error!"); // ex - class atom extends nuc{ .... } causes error
    }
}

public class final_keyword {
    public static void main(String[] args) {
        final double pi = 3.14; // final with variable
        System.out.println("Pi: " + pi);

        num n1 = new num(); // Create object to call mul()
        System.out.println(n1.mul(12, 34));

        nuc n2 = new nuc(); // Create object of final class
        n2.show();
    }
}
