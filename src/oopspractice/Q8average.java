package oopspractice;

import java.util.Scanner;

//Print the average of three numbers entered by user by creating a class named 'Average' having a method
//to calculate and print the average.

class Average{
	Float x,y,z;
	
	void getAverage(){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the First number: ");
		x = sc.nextFloat();
		
		System.out.println("Enter the First number: ");
		y = sc.nextFloat();
		
		System.out.println("Enter the First number: ");
		z = sc.nextFloat();
		
		float avg =(x+y+z)/3;
		System.out.printf("The Average of the three Numberws: %.2f", avg);
		
		sc.close();
		
	}
}


public class Q8average {
	public static void main(String[] args) {
		Average user = new Average();		
		user.getAverage();
	}

}
