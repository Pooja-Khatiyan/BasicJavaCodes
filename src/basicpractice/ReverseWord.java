package basicpractice;

public class ReverseWord {

	public static String reverseWord(String word) {
		String reversed = "";
		for (int i = word.length() - 1; i >= 0; i--) {
			// reversed += word.charAt(i);
			reversed = reversed + word.charAt(i);
		}
		return reversed;
	}

	public static void main(String[] args) {
//		String name = reverseWord("pooja");
//		System.out.println(name);
		String str = "Hello";
		str = str.toLowerCase();
		StringBuilder reversed = new StringBuilder();
		for (int i = str.length() - 1; i >= 0; i--) {
			reversed = reversed.append(str.charAt(i));
		}
		System.out.println(reversed.toString());
		String s = "I love \"java\" coding.";
		System.out.println(s);

	}

}
