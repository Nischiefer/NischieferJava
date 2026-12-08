package oopspractice;

import java.util.Scanner;

//Write a program to print the area of a rectangle by creating a class named 'Area' taking the values of its
//length and breadth as parameters of its constructor and having a method named 'returnArea' which returns
//the area of the rectangle. Length and breadth of rectangle are entered through keyboard.


public class Q7AreaRectUserinput {
	static class Area{
		int l,b;
		
		Area(int l , int b){
			this.l = l;
			this.b = b;
		}
		
		int returnArea() {
			return l*b;
		}
	}

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		
		System.out.println("Enter the Length of Rectangle: ");
		int len = sc.nextInt();
		System.out.println("Enter the Breadth of Rectangle: ");
		int bre = sc.nextInt();
		
		
		Area a1 = new Area(len,bre);
	
		
		System.out.println("Area = " + a1.returnArea());
		sc.close();
	}
}
