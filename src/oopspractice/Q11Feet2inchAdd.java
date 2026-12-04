package oopspractice;
import java.util.Scanner;
//Add two distances in inch-feet by creating a class named 'AddDistance'.

class AddDistance{
	int feet;
	float inches;
	
	
	void setDistance(Scanner sc){			//sc scanner banayera input lincha feet ra inches ko
		System.out.println("Enter Feet: ");
		feet = sc.nextInt();
		
		System.out.println("Enter Inches: ");
		inches = sc.nextFloat();
		
		}
	
	AddDistance add(AddDistance d2) {				//d2 as a parameter aaucha which is to be addded to d1!!
		AddDistance result = new AddDistance();				//d1.add(d2); 		call huncha so this = d1 here!!!
		result.feet = this.feet + d2.feet;
		result.inches = this.inches + d2.inches;
		
		
		//12 inch = 1 Feet
		if(result.inches>=12) {
			result.feet += (int) (result.inches)/12;
			result.inches = result.inches % 12;
			}
		return result;
		}
	
	void display() {
		System.out.print(feet+ "feet  " + inches +" inches");
	}
	
}

public class Q11Feet2inchAdd {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		AddDistance d1 = new AddDistance();
		AddDistance d2 = new AddDistance();
		
		
		System.out.println("Enter First Distance: ");
		d1.setDistance(sc);
		
		System.out.println("Enter Second Distance: ");
		d2.setDistance(sc);
		
		AddDistance sum = d1.add(d2);
		
		System.out.print("\nTotal Distance = ");
		
		sum.display();		
		sc.close();
	}

}
