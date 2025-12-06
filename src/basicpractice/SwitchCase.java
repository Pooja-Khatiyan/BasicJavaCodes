package basicpractice;

public class SwitchCase {

	public static void main(String[] args) {
		String browserName = "CHRome      ";
		int version = 119;
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			if (version == 118) {
				System.out.println("grant permission for the version");
			}else {
				System.out.println("revoke permission for the version");
			}
			System.out.println("chrome is launched");
			break;
		case "firefox":
			System.out.println("firefox is launched");
			break;
		case "safari":
			System.out.println("safari is launched");
			break;
		case "edge":
			System.out.println("edge is launched");
			break;
		default:
			System.out.println("Please pass the right browser name: " + browserName);
			break;
		}

	}

}
