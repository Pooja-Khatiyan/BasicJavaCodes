package throwskeyword;

public class ThrowsKeywords {

	public void m1() {
		System.out.println("m1 method...");
		try {
			m2();
		} catch (ArithmeticException e) {
			e.printStackTrace();
		}
	}

	public void m2() throws ArithmeticException {
		System.out.println("m2 method...");
		m3();
	}

	public void m3() throws ArithmeticException {
		System.out.println("m3 method...");
		int i = 9 / 0;
	}

	public static void main(String[] args) {
		ThrowsKeywords m = new ThrowsKeywords();
		m.m1();
		System.out.println("END");

	}

}
