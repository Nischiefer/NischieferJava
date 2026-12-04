package oopspractice;


//Assign and print the roll number, phone number and address of two students having names "Sam" and
//"John" respectively by creating two objects of class 'Student'.


public class Q3AddressStudent {
	
	public static void main(String[] args) {
		Student std1 = new Student();
		Student std2 = new Student();
		
		std1.name = "Sam";
		std1.roll_no = 1;
		std1.phn = "9800000000";
		std1.add = "Jorpati";
		
		std2.name = "Johnny";
		std2.roll_no = 23;
		std2.phn = "9899999999";
		std2.add = "Baneshwor";
		
		
		std1.printStudent();
		std2.printStudent();
		
		
	}
}
