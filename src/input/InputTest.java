package input;

import java.util.Scanner;

public class InputTest {

	public static void main(String[] args) {
		
//		int a = 900;
//		int b = 600;
		int a,b;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value of a");
		a =sc.nextInt();
		
		System.out.println("Enter value of b");
		b =sc.nextInt();
		
		int s= a+b;
		System.out.println("sum = "+ s);
		
		sc.close();
	}
}
