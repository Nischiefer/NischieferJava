package interface_Practice;
//5. Write a Java program to create an interface Resizable with methods resizeWidth(int width) and 
//resizeHeight(int height) that allow an object to be resized. Create a class Rectangle that implements
//the Resizable interface and implements the resize methods.

interface Resizeable{
	void resizeWidth(int width);
	
	void resizeHeight(int height);
}



public class Q5Resizeabe {
	
	private static class Rectangle implements Resizeable{
		private int width,height;
		
		
		Rectangle(int height,int width){
			this.height = height;
			this.width = width;
		}
		
		@Override
		public void resizeWidth(int width) {
			this.width = width;
			
		}

		@Override
		public void resizeHeight(int height) {
			this.height = height;
			
		}
		
		void display() {
			System.out.println("The new Height = " + height + " and Width is "+ width);
		}
		
		
	}
	
	
	public static void main(String[] args) {
		Rectangle rec = new Rectangle(3,4);
		System.out.println("Original->");
		rec.display();
		
		rec.resizeHeight(6);
		rec.resizeWidth(7);
		
		System.out.println("resized: ->");
		rec.display();
		
		
		
	}
}
