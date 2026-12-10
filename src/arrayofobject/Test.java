package arrayofobject;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Student[] students = new Student[5];
		
//		write object in array
		Scanner sc = new Scanner(System.in);
		
		
		for (int i  = 0;i<students.length;i++) {	
			Student s = new Student();
			
			System.out.println("Enter id: ");
			s.setId(sc.nextInt());
			
			System.out.println("Enter Name: ");
			s.setName(sc.next());
			
			System.out.println("Enter age");
			s.setAge(sc.nextInt());
			
			System.out.println("Enter College: ");
			s.setCollege(sc.next());
			
			System.out.println("Enter city: ");
			s.setCity(sc.next());
			
			students[i] = s;
			
		}
		
		
		//read objects from array
		
		for(Student s: students) {
			System.out.println(s);
		}
		sc.close();
		
	}
}
