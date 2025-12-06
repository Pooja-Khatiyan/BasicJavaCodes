package thisandsuperkeyword;

public class BMW extends Car{

	int speed = 200;
	public BMW() {
		System.out.println("BMW --- const...");
	}
	
	public BMW(int a ) {
		super(10,20);
		System.out.println("BMW --- const... " + a);
	}
	
	@Override
	public void displayInfo() {
		System.out.println("displayinfo --BMW");
		System.out.println(speed);
		System.out.println(super.speed);
		super.displayInfo();
	}

}
