
//### **Question 1: Employee Salary Management (Method Overriding)**
//
//Create a Java program to demonstrate method overriding.
//
//- Create a parent class `Employee` with attributes `name` and `salary`.
//- Define a method `calculateSalary()` in the parent class.
//- Create two child classes: `PermanentEmployee` and `ContractEmployee`.
//- Override the `calculateSalary()` method in both child classes.
//- Permanent employees receive a 20% bonus, whereas contract employees receive a 10% bonus.
//- Display the final salary of both employees.
package abstractionPractice;

	//Abstract parent class
public abstract class Q1Employee {
	private String name;
	private double salary;

	// Constructor to initialize attributes
	public Q1Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}

	// Getters so child classes can access private attributes
	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}

 	// Abstract method to be overridden by child classes
 	public abstract void calculateSalary();

 	// Main method to test the program
 	public static void main(String[] args) {
 		// Using polymorphism (Parent reference, Child object)
 		Q1Employee emp1 = new PermanentEmployee("Aarav Sharma", 50000);
 		Q1Employee emp2 = new ContractEmployee("Sita Thapa", 40000);

 		emp1.calculateSalary();
 		emp2.calculateSalary();
 	}
}


//Child class 1: PermanentEmployee
class PermanentEmployee extends Q1Employee {
	public PermanentEmployee(String name, double salary) {
		super(name, salary); // Calls parent constructor
	}

 	@Override
 	public void calculateSalary() {
     double bonus = getSalary() * 0.20; // 20% bonus
     double finalSalary = getSalary() + bonus;
     System.out.println("Permanent Employee: " + getName() + " | Final Salary: " + finalSalary);
 	}
}

//Child class 2: ContractEmployee
class ContractEmployee extends Q1Employee {
	public ContractEmployee(String name, double salary) {
		super(name, salary); // Calls parent constructor
	}

	@Override
	public void calculateSalary() {
		double bonus = getSalary() * 0.10; // 10% bonus
		double finalSalary = getSalary() + bonus;
		System.out.println("Contract Employee: " + getName() + " | Final Salary: " + finalSalary);
 	}
}
