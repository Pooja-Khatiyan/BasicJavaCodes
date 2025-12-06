package top50Questions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Five_WordFrequency {

	public static void main(String[] args) {
		String input = "Hello java i Love java coding coding is good";
		String [] str = input.split(" ");
		Map<String, Integer> map = new LinkedHashMap<>();
		for (int i = 0; i < str.length; i++) {
			if (!map.containsKey(str[i])) {
				map.put(str[i], 1);
			} else {
				map.put(str[i], map.get(str[i]) + 1);
			}
		}

		Set<String> key = map.keySet();
		for (String e : key) {
			System.out.println("The word '" + e + "' frequency is = " + map.get(e));
		}

	}

}
