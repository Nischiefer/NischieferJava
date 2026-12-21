package javacollection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapTest {
	public static void main(String[] args) {
		//subject = marks
//		Map<String, Integer> map = new HashMap<>();
//		Map<String, Integer> map = new TreeMap<>();
		Map<String, Integer> map = new LinkedHashMap<>();
		
		map.put("math", 90);
		map.put("java", 80);
		map.put("english", 70);
		map.put("nepali", 90);
		
		
		System.out.println(map);
		System.out.println(map.keySet());
		System.out.println(map.values());
		
		for(String key: map.keySet()) {
			System.out.println(key+ " = "+ map.get(key));
		}
		
	}
}
