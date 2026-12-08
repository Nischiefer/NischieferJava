package constructor;

public class User {
	
	//instance variables
	String userName;
	String password;
	
	
//	//default constructor
//	User(){
//		userName = "root";
//		password = "9999";
//	}
	
	
//	//Parameterized Constructor
//	User(String un , String psw){
//		userName = un;
//		password = psw;
//	}
	
	//Constructor Overloading
	User(String un , String psw){			//this is used to represent current object!!
//		this();		//calling default constructor!!
//		this(435,545);//calling parameterized constructor
////		
//		this.userName = userName;			//this.  is used to represent instance!!
//		this.password = password;			//calling instance variables
//		
		this.printUser();// calling instance method
	}
	
	void printUser() {
		System.out.println("Userrname = " + userName);
		System.out.println("Password = " + password);
	}
	
	
	public static void main(String[] args) {
//		User u1 = new User();
		
		User u1 = new User("admin","5678");
		u1.printUser();
		
//		new User().printUser();		//making object without storing it !! just one time use jasto !!
		
		/*
		 * ---------Object/Parent/Root Class -----------------
		 * #Class {@code Object} is the root of the class hierarchy
		 * #Every class has {@code  Object} as a superclass . all objects,including arrays ,implement the methods of this class.
		 */
	}
}
