package abstraction;

public class AbstractionDocs {

	/*
	 * --------------Abstraction---------
	 * #process of hiding implementation details in the program
	 * #To achieve abstraction:
	 * 	a.Abstract class
	 * 	b. Interface
	 * 
	 * 
	 * ----------Abstract Class------------
	 * #class which contains abstract(unimplemented) methods and non-abstract methods
	 * 
	 * #----Abstract method------
	 * 	#method which does not have body/implementation
	 * 	#e.g
	 * 		abstract void sum();
	 * 
	 * #we can't create object of abstract class
	 * #every abstract class must have at least one child class
	 * and child class must override abstract methods.
	 * 
	 * #level of Abstraction (0-100%)
	 * #syntax:
	 * 
	 * 		abstract  class clas_name{
	 * 			//abstract methods
	 * 
	 * 			//non-abstract methods
	 * 
	 * 		}
	 * 
	 * 
	 * -----------------------Interface--------------------
	 * #same as class which contains public abstract methods and public static final variables.
	 * 
	 * #but from jdk-8, interface also contains static and default methods as well.
	 * #we can't create object of Interface
	 * #every interface must have at least one implementation class and impl.class
	 * must override abstract methods.
	 * 
	 * #100% abstraction
	 * #An interface may inherit multiple interfaces at a time .i.e. 
	 * multiple inheritance exist in java with interface
	 * 
	 * #syntax:
	 * 		interface interface_name{
	 * 
	 * 			//public abstract methods
	 * 
	 * 
	 * 			//public static final variables
	 * 		}
	 * 		
	 * 		#from JDK-8
	 * 		interface interface_name{
	 * 
	 * 			//public abstract methods
	 * 
	 * 
	 * 			//public static final variables
	 * 
	 * 
	 * 			default return_type method_name(){
	 * 
	 * 			}
	 * 
	 * 			static return_type method_name(){
	 * 
	 * 			}
	 * 
	 * 		}
	 * 
	 */
}
