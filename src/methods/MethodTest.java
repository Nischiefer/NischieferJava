package methods;

public class MethodTest {
	public static void main(String[] args) {
		
//		add();
		
		
//		printTable(56);
		
		
//		int x = getSumOf1to100();
//		System.out.println("Sum of 100nums: "+x);
		
		System.out.println("Smallest amongst them is"+getSmallest(3,30));
		
	}
	
	
	//1. no return type with no arguments
	static void add() {			//static main bhako le garda static gareko!
		int a = 3434;
		int b = 4545;
		int s=a+b;
		System.out.println("Sum= "+ s);
	}
	//2. no return type with arguments
	static void printTable(int n) {
		
		for(int i=1; i<=10;i++) {
			System.out.println(n+ "X "+i+ "="+(n*i));
		}
	}
	
	//3. return type with no arguments
	static int getSumOf1to100() {
		int s=0;
		for(int i=1;i<=100;i++) {
			s+=i;
		}
		return s;
	}
	
	//4. return type with arguments
	static int getSmallest(int x,int y) {
		return (x<y)?x:y;
		
	}
}
