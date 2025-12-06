package importantInterviewQuestion;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {
		String str = "pppahga";
		char[] ch = str.toCharArray();
		int count = 1;
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < ch.length; i++) {
			if (!map.containsKey(ch[i])) {
				map.put(ch[i], count);
			} else {
				map.put(ch[i], map.get(ch[i]) + count);
			}
		}

		Set<Character> key = map.keySet();
		for (char e : key) {
			if (map.get(e) == count) {
				System.out.println("the first non repeating character is : " + e);
				break;
			}

		}
	}

}
