package inheritancePractice3;
import java.text.NumberFormat;
public class Employee {
	private int empId;
	private String name;
	private String ssn;
	private double salary;
	
	//constructor 
	Employee(int empId,String name,String ssn,double salary){
		this.empId = empId;
		this.name = name;
		this.ssn = ssn;
		this.salary = salary;
	}
	
	void printEmployee() {
		System.out.println("Name = " + getName());
		System.out.println("Employee Id = " + getEmpId());
		System.out.println("SSN = " + getSsn());
		System.out.println("Salary =" + NumberFormat.getCurrencyInstance().format((double)getSalary()));
		System.out.println();
		System.out.println("---------------------------------------------------------------------");
	}
	
	
	//getters ani aauta setter
	public void setName(String name) {
		if(name != null && !name.trim().isEmpty()) {
			this.name = name;
			
		}
		else {
			System.out.println("Invalid Name:  Name cannot be null or Empty!!!!");
		}
	}
	void raiseSalary(double increase) {
		if(increase>0) {
			this.salary += increase;
		}
		else {
			System.out.println("Invalid Raise: Increase must be greater than 0!!!");
		}
	}
	public int getEmpId() {
		return empId;
	}
	public String getName() {
		return name;
	}
	public String getSsn() {
		return ssn;
	}
	public double getSalary() {
		return salary;
	}
	
}
