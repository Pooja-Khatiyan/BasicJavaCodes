package top50Questions;

public class Nine_Palindrome {

	public static void main(String[] args) {
		isPalindrome("Tooth");
	}

	public static void isPalindrome(String str) {
		String reverse = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			reverse += str.charAt(i);
		}
		if (str.equalsIgnoreCase(reverse)) {
			System.out.println("Give String is Palindrome. = " + str);
		} else {
			System.out.println("Give String is not a Palindrome. = " + str);
		}
	}

}
