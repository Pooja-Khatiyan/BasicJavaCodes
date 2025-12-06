package programForInterview;

public class PrintLastThreeChar {

	public static void main(String[] args) {
		String str = "www.google.com";
		char[] ch = str.toCharArray();

		StringBuilder result = new StringBuilder();
		for (int i = ch.length - 3; i < ch.length; i++) {
			result.append(ch[i]);
		}
		System.out.println(result.toString());
	}

}
