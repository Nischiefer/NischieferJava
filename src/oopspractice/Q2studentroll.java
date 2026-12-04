package oopspractice;

//Create a class named 'Student' with String variable 'name' and integer variable 'roll_no'. Assign the value
//of roll_no as '2' and that of name as "John" by creating an object of the class Student.


class Student{
	String name;
	int roll_no;String phn;
	String add;
	
	
	void printStudent() {
		System.out.println("The Name of the Student= "+ name);
		System.out.println("The Roll No of the Student= "+ roll_no);
		System.out.println("The Phone No of the Student= "+ phn);
		System.out.println("The Address of the Student= "+ add);
		System.out.println("   ");
		
	}
	
}

public class Q2studentroll {

	
	public static void main(String[] args) {
		
		Student ObjStd1 = new Student();
		
		ObjStd1.name = "John";
		ObjStd1.roll_no = 2;
		
		ObjStd1.printStudent();
		
	}
}
