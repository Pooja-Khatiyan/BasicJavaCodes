package importantInterviewQuestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrangeAccordingToAsciiPosition {

	public static void main(String[] args) {
		String input = "21POOjaZHKBefq!@#$%^&0987TYio";
		List<Character> upper = new ArrayList<>();
		List<Character> lower = new ArrayList<>();
		List<Character> digits = new ArrayList<>();
		List<Character> special = new ArrayList<>();

		// Separate characters
		for (char ch : input.toCharArray()) {
			if (Character.isUpperCase(ch)) {
				upper.add(ch);
			} else if (Character.isLowerCase(ch)) {
				lower.add(ch);
			} else if (Character.isDigit(ch)) {
				digits.add(ch);
			} else {
				special.add(ch);
			}
		}

		// Sort each list (ASCII order automatically)
		Collections.sort(upper);
		Collections.sort(lower);
		Collections.sort(digits);
		Collections.sort(special);

		// Combine into one single string
		String result = listToString(upper) + listToString(lower) + listToString(digits) + listToString(special);

		// Print final result
		System.out.println("Final Sorted String: " + result);
	}

	// Helper function to join characters into string
	private static String listToString(List<Character> list) {
		StringBuilder sb = new StringBuilder();
		for (char c : list)
			sb.append(c);
		return sb.toString();
	}

}
