package arrayofobject;

import java.text.NumberFormat;
import java.util.Scanner;

public class TestEmp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		NumberFormat currency = NumberFormat.getCurrencyInstance();
		
		Employee[] employees = new Employee[10];
		
		//Input 
		for (int i = 0;i<employees.length;i++)
		{
			System.out.println("\nEnter the detais for Employee " + (i+1) + ":");
			
			System.out.print("ID   :");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Name:  ");
			String name = sc.nextLine();
			
			System.out.println("Comapany:  ");
			String company = sc.nextLine();
			
			System.out.println("Salary:    ");
			double salary = sc.nextDouble();
			sc.nextLine();
			
			System.out.println("Department:  ");
			String department = sc.nextLine();
			
			System.out.println("Post:    ");
			String post = sc.nextLine();
			
			System.out.println("City:     ");
			String city  = sc.nextLine();
			
			
			employees[i] = new Employee(id,name,company,salary,department,post,city);
			
		}
		
		//Print 10 Employees
		System.out.println("=======================ALL EMPLOYEES======================");
		for(Employee emp: employees) {
			emp.printEmployee();
		}
		
		//a.find salary
		
		double totSal= 0;
		for(Employee emp : employees) {
			totSal += emp.getSalary();
		}
		
		System.out.println("a> Total Salary of all employees: "+ currency.format(totSal));
		
		//b. Print employees of IT Department
		System.out.println("\n>b Employees in IT Department:");
		for(Employee emp : employees) {
			if(emp.getDepartment().equalsIgnoreCase("IT")) {
				emp.printEmployee();
			}
		}
		
		//c. Count employees of Admin Department
		int admcnt=0;
		for(Employee emp : employees) {
			if(emp.getDepartment().equalsIgnoreCase("Admin")) {
			admcnt++;
			}
		}
		System.out.println("\nc> Number of employees in admin Department =   " +admcnt);
		
		
		//d. Count and print employees of a particular city
		System.out.println("\nEnter city name to search: ");
		String cit = sc.nextLine();
		
		int citcnt=0;
		System.out.println("\nd> Employees in "+ cit+ "City: ");
		for(Employee emp: employees) {
			if(emp.getCity().equalsIgnoreCase(cit)) {
				emp.printEmployee();
				citcnt++;
			}
		}
		System.out.println("Total employees in " + cit + "City : " + citcnt);
		
		//e. Calculate the total salary of a particular department
		System.out.println("Enter the department name to calculate total Salary:  ");
		String dep = sc.nextLine();
		double depsal = 0;
		
		for(Employee emp : employees) {
			if(emp.getDepartment().equalsIgnoreCase(dep)) {
				depsal += emp.getSalary(); 
			}
		}
		System.out.println("e> Total Salary for " + dep + "Department: " + depsal);
		
		//f.Find the highest and lowest salary of employee
		Employee highest = employees[0];
		Employee lowest= employees[0];
		
		for(Employee emp : employees) {
			if(emp.getSalary()>highest.getSalary()) {
				highest = emp;
			}
		
			if(emp.getSalary()<lowest.getSalary()) {
				lowest = emp;
			}
		}
		
		System.out.println("\nf> Highest Paid Employee: " + highest.getName()+ "("+ currency.format(highest.getSalary())+ ")");
		System.out.println("\nf> Lowest Paid Employee: " + lowest.getName()+ "("+ currency.format(lowest.getSalary())+ ")");
		sc.close();
		
	}
}
	
