package top50Questions;

public class ii_StringReverse {

	public static void main(String[] args) {
		//System.out.println(StringReverseWithBuilder("Hello Selenium"));
		System.out.println(StringReverseWithString("Hello Selenium"));
	}

	public static String StringReverseWithBuilder(String input) {

		if (input == null) {
			System.out.println("String value is null..");
			return "";
		}
		input = input.toLowerCase();
		if (input.isBlank()) {
			System.out.println("String is empty");
			return "";
		}
		if (input.length() == 1) {
			System.out.println(input);
			return input;
		} else {

			StringBuilder reverse = new StringBuilder();

			String words[] = input.split(" ");
			for (int i = 0; i < words.length; i++) {
				String word = words[i];

				for (int j = word.length() - 1; j >= 0; j--) {
					reverse.append(word.charAt(j));
				}
				reverse.append(" ");
			}
			return reverse.toString().trim();
		}
	}

	
	public static String StringReverseWithString(String input) {

		if (input == null) {
			System.out.println("String value is null..");
			return "";
		}
		input = input.toLowerCase();
		if (input.isBlank()) {
			System.out.println("String is empty");
			return "";
		}
		if (input.length() == 1) {
			System.out.println(input);
			return input;
		} else {
			String words[] = input.split(" ");
			String output = "";
			for (int i = 0; i < words.length; i++) {
				String word = words[i];

				String reverseWord ="";
				for (int j = word.length() - 1; j >= 0; j--) {
					reverseWord += word.charAt(j);
				}
				output += reverseWord + " ";
				
			}
			return output.trim();
		}
	}

}
