package oopspractice;

//Write a program that would print the information (name, year of joining, salary, address) of three
//employees by creating a class named 'Employee'. The output should be as follows:

//Name 		Year of joining 		Address
//Robert 		1994 			64C- WallsStreat
//Sam 			2000 			68D- WallsStreat
//John 			1999 			26B- WallsStreat


class Employee{
	String name, address;
	int yoj;
	double Salary;
	
	
	void printInfo() {

		// %-10s left-aligns the name in a 10-character wide column
        // %-18d left-aligns the year in an 18-character wide column
        System.out.printf("%-10s %-18d %-22s %.2f%n", name, yoj, address,Salary);
        
	}
}

public class Q10Emp {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		Employee e3 = new Employee();
		
		
		e1.name = "Robert";
		e1.yoj= 1994;
		e1.address = "64C- WalllsStreat";
		e1.Salary = 150000;
		
		e2.name = "Sam";
		e2.yoj= 2000;
		e2.address = "68D- WalllsStreat";
		e2.Salary = 190000;
		
	
		e3.name = "John";
		e3.yoj= 1999;
		e3.address = "28B- WalllsStreat";
		e3.Salary = 250000;
		
		System.out.printf("%-10s %-18s %-22s %s%n","Name","Year of Joining","Address","Salary");
		
		
		Employee emp[] = {e1,e2,e3};
		
		for (Employee x : emp){
			
			x.printInfo();
			
		}
		
	}
}
