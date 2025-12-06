package importantInterviewQuestion;

public class ReverseWithBuilder {

	public static void main(String[] args) {
		String input = null;
		if (input == null) {
			System.out.println("please enter the string");
			return;
		}
		input = input.toLowerCase();
		String words[] = input.split(" ");
		StringBuilder reverse = new StringBuilder();
		if (input.isBlank()) {
			System.out.println("Input is blank");
		}
		if (input.length() == 1) {
			System.out.println(input);
		} else {
			for (int i = 0; i < words.length; i++) {
				String word = words[i];

				for (int j = word.length() - 1; j >= 0; j--) {
					reverse.append(word.charAt(j));
				}
				reverse.append(" ");
			}
			System.out.println(reverse.toString().trim());
		}
	}

}
