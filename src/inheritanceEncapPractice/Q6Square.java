package inheritanceEncapPractice;

public class Q6Square extends Q6Rectangle{
	void sqrprint() {
		System.out.println("Square is a Rectangle!!");
	}
	void print() {
		super.print();
		System.out.println("Square is a Rectangle!!");
	}
}
