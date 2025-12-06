package importantInterviewQuestion;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class WordOccurence {

	public static void main(String[] args) {
		String st = "My name is Pooja Hie Pooja is available java is easy to Learn I am Learning java";
		String[] arr = st.split(" ");
		Map<String, Integer> map = new HashMap<String, Integer>();
		int count = 1;
		for (int i = 0; i < arr.length; i++) {
			if (!map.containsKey(arr[i])) {
				map.put(arr[i], count);
			} else {
				map.put(arr[i], map.get(arr[i] ) + 1);
			}
		}
		Set<String>val = map.keySet();
		for(String e : val) {
			System.out.println("The count of the word : " + e + " = " + map.get(e));
		}
	}

}
