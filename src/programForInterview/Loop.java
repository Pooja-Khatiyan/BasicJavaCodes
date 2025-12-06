package programForInterview;

public class Loop {

	public static void main(String[] args) {

		int i = 1;
		while (i <= 10) {
			System.out.println(i);
			// i++;
			break;
		}

		while (true) {
			System.out.println("Hello");
			break;
		}

		while (i <= 100) {
			if (i % 2 == 0) {
				System.out.print(i +" , ");
			}
//			else {
//				System.out.println(i + " : Odd");
//			}
			i++;
		}
		System.out.println();

		for (char ch = 'a'; ch <= 'z'; ch++) {
			System.out.print(ch + " , ");
		}
		System.out.println();

	}

}
