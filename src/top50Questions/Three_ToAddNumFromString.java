package top50Questions;

import java.util.ArrayList;
import java.util.List;

public class Three_ToAddNumFromString {

	public static void main(String[] args) {
		String input = "gvhg37e3e20902eu2e2e2e8238329832";
		input = input.toLowerCase();
		List<Integer>digits = new ArrayList<>();
		for(char ch : input.toCharArray()) {
			if(Character.isDigit(ch)) {
				digits.add(Character.getNumericValue(ch));
			}
		}
		int sum = 0;
		for(int num : digits) {
			sum +=num;
		}
		System.out.println("addition of the digit is : " + sum);
	}

}
