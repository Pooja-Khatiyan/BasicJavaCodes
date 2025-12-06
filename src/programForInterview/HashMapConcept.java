package programForInterview;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapConcept {

	public static void main(String[] args) {
		HashMap<Integer, String> map = new HashMap<>();
		map.put(12, "Pooja");
		map.put(2, "Siya");
		map.put(6, "Shanvi");

		
		for (Map.Entry<Integer, String> e : map.entrySet()) {
			System.out.print(e.getKey() + " ");
			System.out.print(e.getValue() + " ");
			System.out.println("");
		}

		System.out.println("-----------------------");
		
		Set<Integer> keys = map.keySet();
		for (Integer key : keys) {
			System.out.println(key + " " + map.get(key));
		}
	}

}
