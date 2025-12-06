package basicpractice;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {

	public static Map<String,Integer> getWordFrequency(String str) {
		
		String words [] = str.split(" ");
		Map<String,Integer> map = new HashMap<String,Integer>();
		   for(String word : words) {
			if(!word.isEmpty()) {
				if(map.containsKey(word)) {
					map.put(word, map.get(word)+1);
				}else {
					map.put(word, 1);
				}
			}
		}
		return map;
	}

	public static void main(String[] args) {
		String input = "this is a test this is only a test";
		Map<String, Integer> wordCount = getWordFrequency(input);
		System.out.println("Frequency of words: " + wordCount);

	}

}
