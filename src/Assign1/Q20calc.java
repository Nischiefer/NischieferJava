package Assign1;

import java.util.Scanner;

public class Q20calc {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter First  Integer: ");
		int a = sc.nextInt();
		
		System.out.println("Enter Operator (+,-,*,/): ");
		char op = sc.next().charAt(0);
		
		System.out.println("Enter Second  Integer: ");
		int b = sc.nextInt();
		
		switch(op) {
		case'+':
			System.out.println(a+ "+" + b +""+ " = "+ (a+b));
			break;
		case'-':
			System.out.println(a+ "-" + b +""+ " = "+ (a-b));
			break;
		case'*':
			System.out.println(a+ "*" + b +""+ " = "+ (a*b));
			break;
		case'/':
			if(b!=0) {
				System.out.println(a+ "/" + b +""+ " = "+ (a/b));
			}else {
				System.out.println("Error: Zero Bata divide hudaina NOOB!!!");
			}
			break;
		default:
			System.out.println("Invalid Operator");
		}
		sc.close();
	}
}
