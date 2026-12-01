package array;

import java.util.Scanner;

public class ArrayTest {

	public static void main(String[] args) {
		
		//store and print age of 5 students!
		
		//create array
		int age[] = new int[5];
		
		//write data in array
		Scanner sc = new Scanner(System.in);
		for(int i=0; i<age.length;i++)
		{
			System.out.println("Enter your age:  ");
			age[i]=sc.nextInt();
//			age[i] = 20+(5*i);
			
		}
		//read data in array
		for(int x:age) {
//		System.out.println(age[3]);
		System.out.println(x);
		sc.close();
		}
	}
}
