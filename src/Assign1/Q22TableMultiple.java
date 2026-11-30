package Assign1;

import java.util.Scanner;

public class Q22TableMultiple {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter an Integer for its Table: ");
		int num = sc.nextInt();
		
		for(int i = 1 ; i<=10 ; i++) {
			System.out.println(num + " X " + i + "= "+ (num * i));
		}
		
		sc.close();
	}
}
