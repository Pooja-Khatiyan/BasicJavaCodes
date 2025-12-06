package importantInterviewQuestion;

import java.util.ArrayList;
import java.util.List;

public class AddNumberInString {

	public static void main(String[] args) {

		String input = "VGkh57*^&^%$SD54646F$%67Ghjkd";

		List<Character> digit = new ArrayList<>();

		for (char ch : input.toCharArray()) {
			if (Character.isDigit(ch)) {
				digit.add(ch);
			}
		}
		// String number = listToString(digit);
		int sum = 0;
		for (Character d : digit) {
			sum += Character.getNumericValue(d);
		}
		System.out.println(sum);

	}

}
