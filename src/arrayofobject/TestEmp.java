package arrayofobject;

public class TestEmp {
	public static void main(String[] args) {
		Employee[] ep = new Employee[10];
		double totsal= 0;
		
			Employee e1 = new Employee();
			e1.setId(1);
			e1.setName("Hari");
			e1.setCompany("ABC");
			e1.setSalary(20000);
			e1.setDepartment("IT");
			e1.setPost("Head");
			e1.setCity("KTM");
			
	
		
			
		System.out.println(totsal);
//		for(Employee e:ep) {
//			System.out.println(e);
//		}
		for(Employee e1: ep  ) {
			if(e1.getDepartment() == "IT") {
				System.out.println(e1);
		}
			
		
		
			
			
			
		}
		
		}
	}
