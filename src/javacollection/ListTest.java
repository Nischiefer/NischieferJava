package javacollection;

import java.util.ArrayList;
import java.util.List;

//list chai interface && Arraylist chai class!!

public class ListTest {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
//		List<String> list = new LinkedList<>();
		
		list.add("Nepal");
		list.add("China");
		list.add("Japan");
		list.add("Korea");
		
		System.out.println(list);
		
		list.remove(2);
		//list.remove("Japan");
		System.out.println(list);
		
		System.out.println(list.contains("Japan"));
		
		for(String S : list) {
			System.out.println(S);
		}
		
//		list.clear();
		
	}
}
