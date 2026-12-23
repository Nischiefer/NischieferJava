//### Question 33: Employee Salary Management System (Map)
//
//A company wants to maintain employee information, where each employee has a unique employee ID and a 
//corresponding salary.
//
//Write a Java program using ⁠ HashMap ⁠ to perform the following operations:
//
//•⁠  ⁠Store employee IDs as keys and employee salaries as values.
//
//•⁠  ⁠Insert details of at least 5 employees.
//
//•⁠  ⁠Display all employee IDs and their salaries.
//
//•⁠  ⁠Search for an employee using their ID.
//
//•⁠  ⁠Update the salary of a particular employee.
//
//•⁠  ⁠Find and display the employee receiving the highest salary.
//
//•⁠  ⁠Remove an employee using their ID.
//
//•⁠  ⁠Display the total number of employees.
package javacollection;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q33EmpSalary {
	public static void main(String[] args) {
		HashMap<Integer,Double> emp = new HashMap<Integer,Double>();
		Scanner sc = new Scanner(System.in);
	
		//1.&2.Store emp id as key and sal as values 5 emps
		emp.put(101,30000.0);
		emp.put(102,45000.0);
		emp.put(103,60000.0);
		emp.put(104,15000.0);
		emp.put(105,99000.0);
		
		//3.Display
		System.out.println("--------Employee Salary List: -----");
		for(Map.Entry<Integer, Double> entry: emp.entrySet()) {
			System.out.println("Employee ID: "+ entry.getKey()+ " |Salary: " + entry.getValue());
		}
		
		//4. Search for emp using their id
		System.out.println("\n Enter Emp ID to search: ");
		int idser = sc.nextInt();
		
		if(emp.containsKey(idser)) {
			System.out.println("Bhetyo!! EMployee : "+ idser+ " has Salary: "+ emp.get(idser));
		}else {
			System.out.println("Employee: "+ idser+ " Bhetena!!!!");
		}
		
		//5.Update Salary of an employee
		System.out.println("\nEnter Employee ID to update Salary: ");
		int updSal = sc.nextInt();
		
		if(emp.containsKey(updSal)) {
			System.out.println("Enter New Salary: ");
			double newSal = sc.nextDouble();
			
			emp.put(updSal, newSal);
			System.out.println("Salary Updated for Employee: "+ updSal + " to Salary: "+ emp.get(updSal));
			
		}else {
			System.out.println("Employee : "+ updSal +" Bhetena");
		}
		
		//6.Find and display emp with the highest sal
		
		int maxEmpId = -1;
		double maxSal = Double.MIN_VALUE;
		
		for(Map.Entry<Integer, Double> entry : emp.entrySet()) {
			if(entry.getValue() > maxSal) {
				maxSal = entry.getValue();
				maxEmpId = entry.getKey();
			}
		}
		if(maxEmpId!= -1) {
			System.out.println("\n Highest Paid Employee ID: "+ maxEmpId+ " | Salary: "+ maxSal);
		}
		
		//7.remove an emp using their id
		System.out.println("Enter an Emp Id to remove: ");
		int remId = sc.nextInt();
		
		if(emp.remove(remId) != null) {
			System.out.println("Employee : "+ remId+ " Removed!!");
		}else {
			System.out.println("Employee: " + remId + " NOT FOUND!!!");
		}
		
		//8.Display the total no of employees
		System.out.println("\n -----Updated Employee List-------");
		for(Map.Entry<Integer, Double> entry : emp.entrySet()) {
			System.out.println("Employee ID: "+ entry.getKey()+ " | Salary: "+ entry.getValue());
		}
		
		System.out.println("Total no of employees : "+ emp.size());
		
		sc.close();
		

		
	}
}
