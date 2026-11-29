package Assign1;

import java.util.Scanner;

public class Q16evenorodd {

	public static void main(String[] args) {
		int X;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter  a Number : ");
		X = sc.nextInt();
		
		if(X>0)
				{if(X%2==0) {
			System.out.println("The Number is Even.");
				}
				else {
					System.out.println("The Number is odd!!!");
				}
		}
		else {
			System.out.println("Enter a positive number!!!");
		}
		
		sc.close();
	}
}
