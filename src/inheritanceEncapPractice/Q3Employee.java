package inheritanceEncapPractice;

public class Q3Employee extends Q3Member {
	
	String specialization;
	void prntEmp() {
		
		printSalary();
		System.out.println("Specialization: " + specialization);
		
	}

}
