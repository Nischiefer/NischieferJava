package inheritanceEncapPractice;

public class Q3Manager extends Q3Member{
	String department;
	
	void prntMan() {
		printSalary();
		System.out.println("Department: " + department);
		
		
	}
}
