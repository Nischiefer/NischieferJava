package interface_Practice;
//
//6. Write a Java program to create an interface Drawable with a method draw() that takes no arguments
//and returns void. Create three classes Circle, Rectangle, and Triangle that implement the Drawable 
//interface and override the draw() method to draw their respective shapes.

interface Drawable{
	void draw();
}

public class Q6Draw {
	private static class Circle implements Drawable{

		@Override
		public void draw() {
			
			System.out.println("Circle banyo");
		}
		
		
	}
	private static class Rectangle implements Drawable{

		@Override
		public void draw() {
			System.out.println("REctangle Banyo");
			
		}
		
		
	}
	private static class Triangle implements Drawable{

		@Override
		public void draw() {
			System.out.println("Triangle banyo");
			
		}
		
		
	}
	
	public static void main(String[] args) {
		Drawable rec = new Rectangle();
		Drawable cir = new Circle();
		Drawable tri = new Triangle();
		
		rec.draw();
		cir.draw();
		tri.draw();
	}
	

}
