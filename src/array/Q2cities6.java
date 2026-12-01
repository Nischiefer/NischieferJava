package array;

import java.util.Scanner;
//2.WAP to store and  print name of 6 cities.

public class Q2cities6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String cities[] = new String[6];
		for(int i=0;i<cities.length;i++) {
			System.out.println("Enter a City: ");
			cities[i] = sc.nextLine();
		}
		
		for (String x: cities) {
			System.out.println("City: " + x);
		}
		sc.close();
	}
}
