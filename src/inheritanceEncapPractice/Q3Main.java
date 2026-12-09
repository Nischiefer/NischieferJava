package inheritanceEncapPractice;

public class Q3Main {
	public static void main(String[] args) {
		Q3Employee e = new Q3Employee();
		e.name ="Ramesh" ;
		e.age= 29;
		e.phnno = "9800000000";
		e.add = "Buspark";
		e.sal = 290000;
		e.specialization = "Java Programming";
		
		
		Q3Manager m = new Q3Manager();
		m.name ="Hari" ;
		m.age= 40;
		m.phnno = "9888888888";
		m.add = "America";
		m.sal = 6969000;
		m.department = "CEO";
		
		
		e.prntEmp();
		System.out.println();
		m.prntMan();
	}
}
