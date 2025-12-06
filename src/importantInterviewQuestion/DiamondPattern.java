package importantInterviewQuestion;

public class DiamondPattern {

	public static void main(String[] args) {
		int n = 4;

		// up triangle
		for (int i = 0; i <= n; i++) {
			for (int k = n; k > i; k--) {
				System.out.print(" ");
			}

			for (int j = 0; j < (2 * i + 1); j++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}

		// down triangle
		for (int i = n; i >= 0; i--) {
			for (int k = n; k > i; k--) {
				System.out.print(" ");
			}

			for (int j = 0; j < (2 * i + 1); j++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}

	}

}
