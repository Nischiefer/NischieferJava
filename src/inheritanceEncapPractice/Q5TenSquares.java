package inheritanceEncapPractice;
//Now repeat the above example to print the area of 10 squares. 
//Hint-Use array of objects 
import java.util.Scanner;

public class Q5TenSquares {

	public static void main(String[] args) {
		System.out.println("-----------------10 Squares----------------");
		Scanner sc  = new Scanner(System.in);
		
		Q4Square[] squares = new Q4Square[10];		//array for holding 10 objects
		
		for(int i=0; i < 10 ; i++) {
			System.out.printf("Enter the length of " + (i+1) + "Square = "); 
			int side = sc.nextInt();
			squares[i] = new Q4Square(side);					//10 object creation with 10 input(length)
			System.out.println();
		}
		System.out.println("--------------Areas-----------------------");
		
		for(int i=0; i<10; i++) {
			System.out.println((i+1) + "Square");
			squares[i].area();
			System.out.println();
			
		}
		
		sc.close();
		
	}
}
