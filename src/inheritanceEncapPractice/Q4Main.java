package inheritanceEncapPractice;

import java.util.Scanner;

public class Q4Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("-----------Rectangle----------");
		System.out.println("Enter the length = ");
		int length = sc.nextInt();
		System.out.println("Enter the breadth = ");
		int breadth = sc.nextInt();
		
		Q4Rectangle rect = new Q4Rectangle(length,breadth);
		
		rect.area();
		rect.perimeter();
		
		System.out.println("-----------Square------------");
		System.out.println("Enter the length of Square = ");
		int s = sc.nextInt();
		
		Q4Square sq = new Q4Square(s);
		
		sq.area();
		sq.perimeter();
		
		sc.close();
		
		
	}
}
