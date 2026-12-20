/*
ABSTRACT keyword - marks something as incomplete, it must be implemented elsewhere before use
- can be applied to methods, classes
- if applied to variables causes compile time errors

1. abstract with methods
- abstract methods should be declared without a body, end with semicolon
- any subclass must inherit and OVERRIDE and implement every abstract method it inherits

2. abstract with classes
- may mix abstract with methods and this to implement
- serves as a common templete for subclasses to complete

*/
/*  uncomment this to run abstract with methods 
abstract class shape {
    abstract double area(); // no body and ends with semicolon
}

class square extends shape {
    double side = 5.5;
    double area(){
        return side*side; 
    }
}

public class abstract_keyword {
    public static void main(String[] args){
        square s1 = new square();
        System.out.println(s1.area());
    }
}

 */


abstract class Shape {
    abstract double area();
    void describe() {
        System.out.println("Area = " + area());
    }
}

class Circle extends Shape {
    double r;
    Circle(double r) {
        this.r = r;
    }

    double area() {
        return Math.PI * r * r;
    }
}

class abstract_keyword {
    public static void main(String[] args) {

        Shape s = new Circle(4);
        s.describe();

        // Shape bad = new Shape(); // Compilation error
    }
}