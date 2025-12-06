package basicpractice;

public class ExamMarks {

	public static void main(String[] args) {
		int marks = 89;

		if (marks > 100 || marks < 0) {
			System.out.println("Invalid Marks");
		} else {
			if (marks >= 90) {
				if (marks == 100) {
					System.out.println("Eligible for scholarship");
				}
				System.out.println("Grade A");
			} else if (marks >= 80) {
				System.out.println("Grade B");
			} else if (marks >= 70) {
				System.out.println("Grade c");
			} else if (marks >= 60) {
				System.out.println("average marks need to work hard");
			} else {
				System.out.println("padh lo bhai...");
			}

		}

		String browser = "CH";

		switch (browser.toLowerCase().trim()) {
		case "chrome":
			System.out.println("Chrome is launched...");
			break;
		case "firefox":
			System.out.println("firefox is launched...");
			break;
		case "safari":
			System.out.println("safari is launched...");
			break;

		default:
			System.out.println("please pass the right browser... " + browser);
		}

	}

}
