package methods;

import java.util.Scanner;

/*      
*   Q>  SI and Amount using following methods:
*      a> input
*      b> processing
*      c> output   
*/
public class Q4SI {
	static double p,t,r,si,amt;
	public static void main(String[] args) {
		input();
		processing();
		output();
		
	}
	
	static void input() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Principal (P): ");
		p=sc.nextDouble();
		
		System.out.println("Enter Principal (P): ");
		t=sc.nextDouble();
		
		System.out.println("Enter Principal (P): ");
		r=sc.nextDouble();
		
		sc.close();
	}
	
	static void processing() {
		si = (p*t*r)/100;
		amt = p + si;
	}
	
	static void output() {
		System.out.println("\n----Calculation Result------");
		System.out.println("Simple Interest (SI): "+ si);
		System.out.println("Total Amount: "+amt);
	}
}
