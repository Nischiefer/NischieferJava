package array;
//1.WAP to store and print total,avg price of 10 books. 
import java.util.Scanner;

public class Q1totavgbook {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Double[] books = new Double[10];
		double total = 0;
		System.out.println("Enter the price of books");
		for (int i=0;i<books.length;i++) {
			
			books[i] = sc.nextDouble();
			total += books[i];
		}
		
		double avg = total/(books.length);
		 
		System.out.println("The Total amount for Books: "+total);
		System.out.println("The Average amount for Books: "+avg);
		
		
		
		sc.close();

	}
}
