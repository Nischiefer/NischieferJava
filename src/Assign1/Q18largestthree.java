package Assign1;

import java.util.Scanner;

public class Q18largestthree {
	public static void main(String[] args) {
		double a,b,c;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter A: "); 
		a = sc.nextDouble();
		
		System.out.println("Enter B: ");
		b = sc.nextDouble();
		
		System.out.println("Enter C: ");
		c = sc.nextDouble();
		if (a == b && b == c) {
            System.out.println("All three numbers are equal.");
        } else if (a >= b && a >= c) {
            System.out.println(a + " is the largest number.");
        } else if (b >= a && b >= c) {
            System.out.println(b + " is the largest number.");
        } else {
            System.out.println(c + " is the largest number.");
        }
		
		sc.close();
	
	}
}
