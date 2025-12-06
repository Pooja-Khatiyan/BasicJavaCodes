package basicpractice;

public class ThrowsKeyword {

	public void m1() throws InterruptedException {
		System.out.println("M1 method");
		Thread.sleep(10);
	}

//	public void m1() throws ArithmeticException {
//		System.out.println("M1.... method");
//		m2();
//	}
//	
//	public void m2() throws ArithmeticException {
//		System.out.println("M2.... method");
//		m3();
//	}
//	
//	public void m3()  throws ArithmeticException{
//		int i = 9 /0 ;
//		System.out.println("M3.... method");
//	}

	public static String revString(String str) {
		int len = str.length() - 1;
		String rev = "";
		for (int i = len; i >= 0; i--) {
			rev += str.charAt(i);
		}
		return rev;
	}

	public static void main(String[] args) throws Exception {
		ThrowsKeyword obj = new ThrowsKeyword();
		obj.m1();
		System.out.println("Handling throws");
		String name = revString("Suman");
		System.out.println(name);
	}

}
