package importantInterviewQuestion;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfCharacter {

	public static Map<Character,Integer> getCharFrequency(String str) {
		Map<Character,Integer>map = new HashMap<Character,Integer>();
		char [] ch = str.toCharArray();
		for(char ch1 : ch) {
			if (ch1 != ' ') {
				if(map.containsKey(ch1)) {
					map.put(ch1, map.get(ch1) + 1);
				}else {
					map.put(ch1, 1);
				}
			}
		}
		return map;
	}

	public static void main(String[] args) {
		String input = "pooja khatiyan";
		Map<Character, Integer> frequencyMap = getCharFrequency(input);
		System.out.println("Character Frequency: " + frequencyMap);
	}
}
