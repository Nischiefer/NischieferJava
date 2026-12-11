package arrayofobject;
import java.text.NumberFormat;
/*
* Q> WAP to store and print data 
*    of 10 Employees(id,name,company,salary,department,post,city):
*    
*    a> find total salary of employee.
*    b> print employees of IT department.
*    c> count employees of Admin department.
*    d> count and print employees of particular city.
*    e> calculate total salary of particular department.
*    f> find highest and lowest salary of employee.
 */
public class Employee {
	    private int id;
	    private String name;
	    private String company;
	    private double salary;
	    private String department;
	    private String post;
	    private String city;

	    // Constructor
	    public Employee(int id, String name, String company, double salary, String department, String post, String city) {
	        this.id = id;
	        this.name = name;
	        this.company = company;
	        this.salary = salary;
	        this.department = department;
	        this.post = post;
	        this.city = city;
	    }

	    // Method to display employee details
	    public void printEmployee() {
	        System.out.println("ID         : " + id);
	        System.out.println("Name       : " + name);
	        System.out.println("Company    : " + company);
	        System.out.println("Salary     : " + NumberFormat.getCurrencyInstance().format(salary));
	        System.out.println("Department : " + department);
	        System.out.println("Post       : " + post);
	        System.out.println("City       : " + city);
	        System.out.println("--------------------------------------------------");
	    }

	    // Getters
	    public int getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public String getCompany() {
	        return company;
	    }

	    public double getSalary() {
	        return salary;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    public String getPost() {
	        return post;
	    }

	    public String getCity() {
	        return city;
	    }
	

}
