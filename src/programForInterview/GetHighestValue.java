package programForInterview;

public class GetHighestValue {

	public static void main(String[] args) {
		int i = 510;
		int j = 200;
		int k = 300;

		if (i > j && i > k) {
			System.out.println("i is the largest number : " + i);
		} else if (j > k) {
			System.out.println("j is largest number : " + j);
		} else {
			System.out.println("k is the largest number : " + k);
		}

	}

}
