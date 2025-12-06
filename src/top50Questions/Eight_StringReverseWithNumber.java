package top50Questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Eight_StringReverseWithNumber {

	public static void main(String[] args) {
		String input = "Pooja123Choudhary";
		input = input.toLowerCase();
		List<Character> digit = new ArrayList<>();
		List<Character> alpha = new ArrayList<>();

		for (char ch : input.toCharArray()) {
			if (Character.isDigit(ch)) {
				digit.add(ch);
			} else {
				alpha.add(ch);
			}
		}

		List<Character> firstName = new ArrayList<>(alpha.subList(0, 5));
		List<Character> lastName = new ArrayList<>(alpha.subList(5, alpha.size()));

		Collections.reverse(firstName);
		Collections.reverse(lastName);
		Collections.reverse(digit);

		System.out.println(listToString(firstName) + listToString(digit) + listToString(lastName));

	}

	public static String listToString(List<Character> list) {
		StringBuilder sb = new StringBuilder();
		for (char ch : list) {
			sb.append(ch);
		}
		return sb.toString();

	}

}
