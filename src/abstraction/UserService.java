package abstraction;

import java.io.Serializable;
import java.util.List;

public interface UserService extends CommonService,Serializable,List<String>{
		
//	public abstract void addUser();			interface ma public abstract bydefault huncha so narakhda ni huncha
	void addUser();
	void deleteUser();
	
	
	//from JDK-8 : default and static methods in interface
	default void show() {
	//implementation in impl. class	
	}
	
	static void email() {
	//implementation in same interface
	}
	
	
}
