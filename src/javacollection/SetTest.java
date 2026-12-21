package javacollection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetTest {
	public static void main(String[] args) {
//		Set<String> hset = new HashSet<>();
//		Set<String> hset = new TreeSet<>();
		Set<String> hset = new LinkedHashSet<>();
		
		hset.add("java");
		hset.add("html");
		hset.add("CSS");
		hset.add("java");
		hset.add("js");
		hset.add("android");
		hset.add("html");
		hset.add("php");
		
		System.out.println(hset);
	}
}
