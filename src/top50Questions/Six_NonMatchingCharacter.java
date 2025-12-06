package top50Questions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Six_NonMatchingCharacter {

	public static void main(String[] args) {
		String input = "hswhd72ey37yduhdwyduw!@#$%^&*d8ue2d";
		char ch[] = input.toCharArray();
		Map<Character, Integer> map = new LinkedHashMap<>();
		for (int i = 0; i < ch.length; i++) {
			if (!map.containsKey(ch[i])) {
				map.put(ch[i], 1);
			} else {
				map.put(ch[i], map.get(ch[i]) + 1);
			}
		}
		
		System.out.println("Non Matching Characters are: ");
		Set<Character> key = map.keySet();
		for (char e : key) {
			if (map.get(e) == 1) {
				System.out.print(e);
			}
		}

	}

}
