package abstractionPractice;
//### **Question 3: Department and Employee Management (Aggregation)**
//
//Create a Java program to demonstrate aggregation.
//
//- Create a class `Employee` with attributes `employeeId`, `name`, and `salary`.
//- Create another class `Department` with attributes `departmentName` and `departmentId`.
//- The `Department` class should contain an `Employee` object as a reference.
//- Create a method to display department and employee details.
//- Create employee objects independently and pass them to the department.
//- Demonstrate that an employee can exist independently of a department.

class Employee{
	private int employeeId ;
	private String name;
	private double salary;
	
	public Employee(int employeeId,String name,double salary) {
		this.employeeId = employeeId;
		this.name = name;
		this.salary =salary;
	}
	public void displayEmployee() {
		System.out.println("Employee ID: " + employeeId + ", Name: " + name + ", Salary: Rs. " + salary);
	}
	
}

class Department{
	private String departmentName;
	private int departmentId;
	private Employee employee;		//Aggregation : HAS-A reference to Employee
	
    public Department(int departmentId, String departmentName, Employee employee) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.employee = employee;
    }

    public void displayDetails() {
        System.out.println("Department ID: " + departmentId + ", Department Name: " + departmentName);
        if (employee != null) {
            employee.displayEmployee();
        } else {
            System.out.println("No employee assigned to this department.");
        }
        System.out.println("--------------------------------------------------");
    }

}
public class Q3Depart_Employee_Agree {
    public static void main(String[] args) {
        // 1. Create Employee objects independently
        Employee emp1 = new Employee(101, "Aarav Sharma", 65000.0);
        Employee emp2 = new Employee(102, "Sita Thapa", 72000.0);

        // 2. Pass an existing Employee object into a Department
        Department itDept = new Department(1, "Information Technology", emp1);
        itDept.displayDetails();

        // 3. Demonstrate that emp2 exists independently without a Department
        System.out.println("Unassigned Employee (Exists Independently):");
        emp2.displayEmployee();
        System.out.println("--------------------------------------------------");

        // 4. Even if the Department reference is removed, emp1 still exists
        itDept = null;
        System.out.println("After IT Department is removed, emp1 still exists:");
        emp1.displayEmployee();
    }
}