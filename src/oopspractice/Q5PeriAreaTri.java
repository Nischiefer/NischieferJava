package oopspractice;
//Write a program to print the area and perimeter of a triangle having sides of 3, 4 and 5 units by creating a
//class named 'Triangle' with constructor having the three sides as its parameters.

class Trianglee{
	int p,b,h;
	
	//Parameterized Constructor!!!
	Trianglee(int p, int b, int h){
		this.p =  p;
		this.b =  b;
		this.h =  h;
		
	}
	
	int getPerimeter() {
		return (p+b+h);
	}
	void getArea(){
		
		//semi perimeter  
		int peri1 =getPerimeter();
		double s = peri1/2.0;
		
		
		double area = Math.sqrt(s*(s-p)*(s-b)*(s-h));
		
		System.out.println("Peri  = "+ peri1);
		System.out.println("Area  = "+ area);
	}
}

public class Q5PeriAreaTri {
	
	public static void main(String[] args) {
		Trianglee T1 = new Trianglee(3,4,5);
		T1.getArea();
	}
	

}
