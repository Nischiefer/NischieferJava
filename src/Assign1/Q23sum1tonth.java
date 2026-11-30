package Assign1;

import java.util.Scanner;

public class Q23sum1tonth {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a positive Integer!: ");
		int n = sc.nextInt();
		int sum = 0;
		
		if(n<1) {
			System.out.println("Enter a positive natural number greater than 0.: ");
		}else {
			
			for(int i =1; i<=n;i++) {
				sum+=i;
			}
		}
		System.out.println("Sum of numbers from 1 to " + n + " is: " + sum);
		sc.close();
	}
}
