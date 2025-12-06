package abstractclass;

public class LoginPage extends Page {

	public LoginPage(){
		System.out.println("Login Page const...");
	}

	public LoginPage(int a ) {
		super(a);
		System.out.println("Login Page const..." + a);
	}
}
