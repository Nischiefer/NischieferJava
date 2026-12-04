package oopspractice;
import java.util.Scanner;


//Write a program to print the area of a rectangle by creating a class named 'Area' having two methods.
//First method named as 'setDim' takes length and breadth of rectangle as parameters and the second
//method named as 'getArea' returns the area of the rectangle. Length and breadth of rectangle are entered
//through keyboard.



class Area{					//class banako
	int length;
	int breadth;
	
	
	//methiod ya banaye!
	void setDim(int l, int b) {
		length = l;
		breadth = b;
		
	}
	
	int getArea() {
		
		return length * breadth;
		
	}
	
}

public class Q1Area {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter the Length of the Rectangle: ");
		int l = sc.nextInt();
		
		System.out.println("Enter the Breadth of the Rectangle: ");
		int b = sc.nextInt();
		
		Area rectObj = new Area(); 	// object banako
		
		rectObj.setDim(l ,b);
		
		System.out.println("The Area of the Reectangle is: " + rectObj.getArea());
		
		
		sc.close();
		
	}
	
}

