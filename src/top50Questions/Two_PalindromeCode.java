package top50Questions;

public class Two_PalindromeCode {

	public static void main(String[] args) {
		palindrome("pooha");
	}

	public static void palindrome(String input) {
		input = input.toLowerCase();
		String reverse = "";
		for (int i = input.length() - 1; i >= 0; i--) {
			reverse += input.charAt(i);
		}

		if (input.equals(reverse)) {
			System.out.println("Give String is palindrome");
		} else {
			System.out.println("Given String is not a palindrome");
		}
	}

}
