package programForInterview;

public class TwoDArray {

	public static void main(String[] args) {
		int num[][] = { { 100, 808, 90, 890 }, { 9999, 344, 34, 44 }, { 68, 78, 78, 89 } };
		System.out.println("length of 2-D array : " + num.length);

		for (int row = 0; row < num.length; row++) {
			System.out.print("[");
			for (int col = 0; col < num[0].length; col++) {
				System.out.print(num[row][col] + " ");
			}
			System.out.print("]");
			System.out.println( );
		}

	}

}
