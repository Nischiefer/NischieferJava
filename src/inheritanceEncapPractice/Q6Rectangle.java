package inheritanceEncapPractice;

public class Q6Rectangle extends Q6Shape{
	void recprint() {
		System.out.println("This is a Rectangular Shape!!");
	}
	@Override
	void print() {
		super.print();
		System.out.println("This is a Rectangular Shape!!");
	}
}
