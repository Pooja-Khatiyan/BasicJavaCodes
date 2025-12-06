package importantInterviewQuestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReverseAtPlace {

	public static void main(String[] args) {
		String input = "Pooja123Choudhary";
		List<Character> digit = new ArrayList<>();
		List<Character> alpha = new ArrayList<>();
		input = input.toLowerCase();
		for (char ch : input.toCharArray()) {
			if (Character.isDigit(ch)) {
				digit.add(ch);
			} else {
				alpha.add(ch);
			}
		}
		List<Character> firstName = new ArrayList<>(alpha.subList(0, 5));
		List<Character> secondName = new ArrayList<>(alpha.subList(5, alpha.size()));
		Collections.reverse(digit);
		Collections.reverse(firstName);
		Collections.reverse(secondName);
		System.out.println(listToString(firstName) + listToString(digit) + listToString(secondName));
	}

	private static String listToString(List<Character> list) {
		StringBuilder sb = new StringBuilder();
		for (char ch : list) {
			sb.append(ch);
		}
		return sb.toString();
	}
}
