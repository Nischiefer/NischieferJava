package interface_Practice;
//1. Write a Java program to create an interface Shape with the getArea() method. Create three classes Rectangle, Circle, and Triangle that implement the Shape interface. Implement the getArea() method for each of the three classes.




// Interface
interface Shape {
    double getArea(); // Implicitly public and abstract
}

// Class 1: Rectangle
class Rectangle implements Shape {
    private double length;
    private double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double getArea() {
        return length * breadth;
    }
}

// Class 2: Circle
class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

// Class 3: Triangle
class Triangle implements Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}

// Main class
public class Q1InterfaceShape {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(10.0, 4.0);
        Shape circle = new Circle(5.0);
        Shape triangle = new Triangle(6.0, 8.0);

        System.out.printf("Rectangle Area: %.2f%n", rectangle.getArea());
        System.out.printf("Circle Area: %.2f%n", circle.getArea());
        System.out.printf("Triangle Area: %.2f%n", triangle.getArea());
    }
}
