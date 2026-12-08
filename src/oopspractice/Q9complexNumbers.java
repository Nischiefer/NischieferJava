package oopspractice;
//Print the sum, difference and product of two complex numbers by creating a class named 'Complex' with
//separate methods for each operation whose real and imaginary parts are entered by user
import java.util.Scanner;

class Complex{
	double real;
	double imag;
	
	// Constructor to initialize real and imaginary parts.
	Complex(double real, double imag){
		this.real = real;
		this.imag = imag;
	}
	
	//Method to calculate sum
	public Complex add(Complex other) {
		double newReal = this.real + other.real ;
		double newImag = this.imag + other.imag;
		return new Complex(newReal , newImag);
	}
	
	//Method to calculate difference
	public Complex subtract(Complex other) {
		double newReal = this.real - other.real;
		double newImag = this.imag - other.imag;
		return new Complex(newReal, newImag);
	}
	
	//Method to calculate product
	public Complex multiply(Complex other) {
		double newReal = (this.real*other.real) - (this.imag*other.imag);
		double newImag = (this.real*other.imag)+ (this.imag* other.real);
		return new Complex(newReal,newImag);
	}
	
	//Method to print the complex number cleanly
	public void display() {
		if(imag>=0) {
			System.out.println(real + " + " + imag + "i");
		}else {
			System.out.println(real + " - "+ Math.abs(imag)+ "i");
		}
	}
}


public class Q9complexNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Input for the first complex number
		System.out.println("Enter real and imaginary parts of first complex number: ");
		double r1 = sc.nextDouble();
		double i1 = sc.nextDouble();
		Complex c1 = new Complex(r1,i1);
		
		//Input for the second complex number
		System.out.println("Enter real imaginary parts of second complex number: ");
		double r2 = sc.nextDouble();
		double i2 = sc.nextDouble();
		Complex c2 = new Complex(r2,i2);
		
		//Perform operations
		Complex sum = c1.add(c2);
		Complex diff = c1.subtract(c2);
		Complex prod = c1.multiply(c2);
		
		//Print results
		System.out.println("Sum: ");
		sum.display();
		
		System.out.println("Difference: ");
		diff.display();
		
		System.out.println("Product: ");
		prod.display();
		
		sc.close();
	}

}
