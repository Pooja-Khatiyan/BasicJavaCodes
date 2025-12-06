package basicpractice;

public class Reverse {

	public String reverseString(String str) {
		if (str == null) {
			System.out.println("String is null");
			return null;
		}

		if (str.isBlank()) {
			System.out.println("String is blank");
			return str;
		}
		String words[] = str.split(" ");
		if (words.length == 1) {
			return str;
		}

		String revString = "";
		int len = words.length - 1;
		for (int i = 0; i <= len; i++) {
			String word = words[i];

			String revWord = "";
			int leng = word.length() - 1;
			for (int j = leng; j >= 0; j--) {
				revWord += word.charAt(j);
			}
			revString += revWord + " ";
		}
		return revString;
	}

	public static void main(String[] args) {
		Reverse r = new Reverse();
		String revWords = r.reverseString("I love java coding");
		System.out.println(revWords);

	}

}
