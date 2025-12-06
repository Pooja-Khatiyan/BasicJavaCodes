package importantInterviewQuestion;

import java.util.Arrays;

public class AnagramStrings {

	public static void main(String[] args) {
		String str1 = "Stop";
		String str2 = "opts";

		char[] ch1 = str1.toLowerCase().toCharArray();
		char[] ch2 = str2.toLowerCase().toCharArray();

		Arrays.sort(ch1);
		Arrays.sort(ch2);
		if (Arrays.equals(ch1, ch2)) {
			System.out.println("Given String are Anagram");
		} else {
			System.out.println("Given string is not Anagram");
		}

	}

}
