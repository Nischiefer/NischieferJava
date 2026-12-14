package aggregation;

public class Test {
	public static void main(String[] args) {
		Car c = new Car();
		c.setColor("blue");
		c.setModel("XMY900");
		c.setPrice(890000);
		
		
		Employee emp = new Employee();
		emp.setId(12);
		emp.setName("Hari");
		emp.setPost("CEO");
		emp.setSalary(80000);
		emp.setCar(c);
		
		System.out.println("Id = "+ emp.getId());
		System.out.println("Name = "+ emp.getName());
		System.out.println("Sal = "+ emp.getSalary());
		System.out.println("--------Car Info----");
		System.out.println("Model = "+ emp.getCar().getModel());
		System.out.println("Color = "+ emp.getCar().getColor());
		System.out.println("Price = "+ emp.getCar().getPrice());
		
	}
}
