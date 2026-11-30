package Assign1;

import java.util.Scanner;

public class Q19kindoftriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the 3 Sides of triangle");
		double x= sc.nextDouble();
		double y= sc.nextDouble();
		double z= sc.nextDouble();
		
		if(x>0 && y>0 && z>0 && (x + y > z) && (x + z > y) && (y + z > x)) {
			
			if(x==y & y==z) {
				System.err.println("Equilateral Triangle!!!");
			}else if(x==y || y==z || x==z) {
				System.out.println("Isosceles Triangle!!!");
			}
			else {
				System.out.println("Scalene Triangle!!!");
			}	
		}else {
			System.out.println("JPT Triangle!!!");
		}
		
		sc.close();
	}
}
