package abstractionPractice;
//### **Question 5: Shape Area Calculator (Abstract Class)**
//
//Create a Java program to demonstrate abstract classes and method overriding.
//
//- Create an abstract class `Shape`.
//- Declare an abstract method `calculateArea()`.
//- Create three subclasses: `Circle`, `Rectangle`, and `Triangle`.
//- Implement the `calculateArea()` method in each subclass.
//- Use appropriate attributes such as radius, length, breadth, and height.
//- Create objects of all three subclasses and display their respective areas.
//- Use a parent class reference to demonstrate runtime polymorphism.



//Abstract parent class
abstract class Shape {
 // Abstract method to be implemented by subclasses
 public abstract double calculateArea();

 // Concrete helper method shared by all shapes
 public void displayArea(String shapeName) {
     System.out.printf("%s Area: %.2f%n", shapeName, calculateArea());
 }
}

//Subclass 1: Circle
class Circle extends Shape {
 private double radius;

 public Circle(double radius) {
     this.radius = radius;
 }

 @Override
 public double calculateArea() {
     return Math.PI * radius * radius;
 }
}

//Subclass 2: Rectangle
class Rectangle extends Shape {
 private double length;
 private double breadth;

 public Rectangle(double length, double breadth) {
     this.length = length;
     this.breadth = breadth;
 }

 @Override
 public double calculateArea() {
     return length * breadth;
 }
}

//Subclass 3: Triangle
class Triangle extends Shape {
 private double base;
 private double height;

 public Triangle(double base, double height) {
     this.base = base;
     this.height = height;
 }

 @Override
 public double calculateArea() {
     return 0.5 * base * height;
 }
}

//Main class
public class Q5ShapeAreaCalc {
 public static void main(String[] args) {
     // Parent class references pointing to subclass objects (Runtime Polymorphism)
     Shape circle = new Circle(5.0);
     Shape rectangle = new Rectangle(10.0, 4.0);
     Shape triangle = new Triangle(6.0, 8.0);

     // Displaying areas
     circle.displayArea("Circle");
     rectangle.displayArea("Rectangle");
     triangle.displayArea("Triangle");
 }
}
