package basicpractice;

import java.util.Arrays;

public class EvenOdd {

	public static void main(String[] args) {
		for (int n = 1; n <= 40; n++) {
			if (n % 2 == 0) {
				System.out.println(n + ": even number");
			} else {
				System.out.println(n + ": odd number");
			}
		}

		System.out.println("Table of 2");
		for (int n = 1; n <= 10; n++) {
			System.out.println("2 * " + n + " = " + (2 * n));
		}

		int n = 1;
		do {
			System.out.println(n);
			n++;
		} while (n <= 10);

		System.out.println("-----reverse------");
		int i = 10;
		do {
			System.out.println(i);
			i--;
		} while (i >= 1);

		int l[] = new int[4];
		System.out.println(Arrays.toString(l));

		String name[] = new String[4];
		name[0] = "Pooja";
		name[1] = "Priya";
		System.out.println(Arrays.toString(name));
//		for (int h = 0; h <name.length; h++) {
//			if (name[0].equals("Pooja")) {
//				System.out.println("Print hi...");
//				break;
//			}
//		}

		for (String e : name) {
			System.out.println(e);
		}

		int f[][] = new int[4][5];
		for (int row = 0; row < f.length; row++) {
			for (int col = 0; col < f[0].length; col++) {
				System.out.print(f[row][col] + " ");
			}
			System.out.println();
		}

	}

}
