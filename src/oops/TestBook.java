package oops;

import java.util.Scanner;

public class TestBook {

	
	public static void main(String[] args) {
		Book b1 = new Book();
		b1.name="Math";
		b1.Author="C.M.Joshi";
		b1.price = 4000;
		b1.printBookInfo();
		
		
		Scanner sc = new Scanner(System.in);
		
		Book b2 = new Book();
		System.out.println("Enter Book Name: ");
		b2.name = sc.nextLine();
		System.out.println("Enter Book Author: ");
		b2.Author = sc.nextLine();
		System.out.println("Enter Book Price: ");
		b2.price = sc.nextInt();
		b2.printBookInfo();
		
		sc.close();
	}
}
