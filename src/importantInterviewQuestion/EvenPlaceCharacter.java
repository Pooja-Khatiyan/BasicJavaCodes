package importantInterviewQuestion;

public class EvenPlaceCharacter {

	public static void main(String[] args) {
		String input = "Hello Mommy i Love you";
		char[] ch = input.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			if ((i + 1) % 2 == 0) {
				System.out.print(ch[i]);
			}
		}

	}

}
