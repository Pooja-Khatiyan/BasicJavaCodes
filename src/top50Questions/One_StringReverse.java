package top50Questions;

public class One_StringReverse {

	public static void main(String[] args) {
		String input = "gfghcdhhghew";
		//reverseWithCharArray(input);
		reverseWithString(input);

	}

	public static void reverseWithCharArray(String input) {
		char ch[] = input.toCharArray();
		for (int i = ch.length - 1; i >= 0; i--) {
			System.out.print(ch[i]);
		}
	}
	public static void reverseWithString(String input) {
		for (int i = input.length() - 1; i >= 0; i--) {
			System.out.print(input.charAt(i));
		}
	}

}
