package oopspractice;

//Write a program to print the area and perimeter of a triangle having sides of 3, 4 and 5 units by creating a
//class named 'Triangle' without any parameter in its constructor.

class Triangle{
	
	int p,b,h;
	
	//default constructor
	Triangle(){
		p = 3;
		b = 4;
		h = 5;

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



public class Q4areaPeriTri {
	
	public static void main(String[] args) {
		Triangle T1 = new Triangle();
		T1.getArea();
		
	}
	
}
