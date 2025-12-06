package basicpractice;

public class CallByRef {

	public static void sendMail(CallByRef ref) {
		System.out.println("Send mail...");
		ref.readMail();
	}

	public void readMail() {
		System.out.println("ReadMail...");
	}

	public static void main(String[] args) {
		CallByRef obj = new CallByRef();
		CallByRef.sendMail(obj);

	}

}
