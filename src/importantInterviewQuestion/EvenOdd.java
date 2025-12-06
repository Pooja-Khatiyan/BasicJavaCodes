package importantInterviewQuestion;

public class EvenOdd {

	public static void main(String[] args) {
		byte num = 101;
		if (num % 2 == 0) {
			System.out.println("Number is an even : " + num);
		} else {
			System.out.println("Number is an odd : " + num);
		}
		System.out.println(Runtime.getRuntime().totalMemory());
		System.out.println(Runtime.getRuntime().freeMemory());

		int n = 10;
		do {
			System.out.println(n);
			n--;
		} while (n > 0);

	}

}
