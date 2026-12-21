package interface_Practice;

// 2. Write a Java program to create an Animal interface with a method called bark()
// that takes no arguments and returns void. Create a Dog class that implements Animal
// and overrides bark() to print "Dog is barking"

interface Animal {
    void bark();
}

class Dog implements Animal {
    @Override
    public void bark() {
        System.out.println("Dog is barking");
    }
}

public class Q2Animal {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.bark();
    }
}
