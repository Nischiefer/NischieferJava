package methods;

import java.util.Scanner;

/*
 *   Q1>  WAP to calculate total salary of following post :
 *   
 *      post         basic salary      bonus   total salary 
 *    ---------     --------------    -------  --------------
 *    MD                 230000         20%         ?
 *    CEO                250000         25.79%      ?
 *    MANAGER            176000         16 %        ?
 *    HELPER             145900         9%          ?
 *  ---------------------------------------------------
 */
public class Q1Salary {

	public static void main(String[] args) {
		Salary();

		
	}
	
	static void Salary() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter yout Post: ");
		String post = sc.nextLine();
		
		double amt,bon=0,sal=0;

		switch(post) {
		case "MD":
			amt = 230000;
			bon = (amt*20)/100;
			sal= amt + bon;
//			System.out.println("Your Total Salary is: "+ sal);
			break;
		case "CEO":
			amt = 250000;
			bon =(amt*25.79)/100;
			sal= amt + bon;
//			System.out.println("Your Total Salary is: "+ sal);
			break;
		case "MANAGER":
			amt = 176000;
			bon =(amt*16)/100;
			sal= amt + bon;
//			System.out.println("Your Total Salary is: "+ sal);
			break;
		case "Helper":
			amt = 145900;
			bon =(amt* 9)/100;
			sal= amt + bon;
//			System.out.println("Your Total Salary is: "+ sal);
			break;
		
			default: 
				System.out.println("Enter a Valid Post!!");
			
		}
		System.out.println("Your Total Salary is: "+ sal);
		
		sc.close();
		

	}
}
