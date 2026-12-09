package inheritance;

public class Programmer extends Employee{
	
	String proglang;
	String project;
	int bonus;
	
	void print() {
		super.print();			//super calls the parent class's method!! In this case Employee class ko
		System.out.println("Prog.lang = "+ proglang);
		System.out.println("PRroject= "+ project);
		System.out.println("Bonus = "+ bonus);
	}
}
