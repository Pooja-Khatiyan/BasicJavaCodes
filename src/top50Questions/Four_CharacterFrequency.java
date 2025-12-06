package top50Questions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Four_CharacterFrequency {

	public static void main(String[] args) {
		String input = "hbcgdjf76e784yusd9089@#%$";
		Map<Character, Integer> map = new LinkedHashMap<>();
		char ch[] = input.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			if (!map.containsKey(ch[i])) {
				map.put(ch[i], 1);
			} else {
				map.put(ch[i], map.get(ch[i]) + 1);
			}
		}

		Set<Character> key = map.keySet();
		for (char e : key) {
			System.out.println("The character '" + e + "' frequency is = " + map.get(e));
		}
	}

}
