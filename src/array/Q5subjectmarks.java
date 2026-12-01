package array;

import java.util.Scanner;

/*5.
 *     subject         Marks
 *     -------      ----------
 *     Math 			99
 *     English			80
 *     Nepali          87
 *     Computer        88
 *     Science         69
 *  ----------------------------
 *      Total          ?
 *      Percent        ? %
 *  -----------------------------        
  */
public class Q5subjectmarks {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		String sub[] = {"Math", "English", "Nepali","Computer","Science"};
		int marks[] = new int[sub.length];
		int total =0;
		
		for(int i = 0; i<sub.length;i++) {
			System.out.println("Enter Marks for "+ sub[i] +": ");
			marks[i] = sc.nextInt();
			total += marks[i];
			
		}
		double per = total / sub.length;
		System.out.println("Total Marks: " + total);
		System.out.println("Percentage : " + per);
		sc.close();
	} 
}
