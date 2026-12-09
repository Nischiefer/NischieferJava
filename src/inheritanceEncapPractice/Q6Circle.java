package inheritanceEncapPractice;

public class Q6Circle  extends Q6Shape{
	void cirprint() {
		System.out.println("This is a Circular Shape!!");
	}
	@Override
	void print() {
		super.print();
		System.out.println("This is a Circular Shape!!");
	}
	
}
