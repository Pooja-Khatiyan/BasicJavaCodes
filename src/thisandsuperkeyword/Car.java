package thisandsuperkeyword;

public class Car {

	int speed = 100;
	public Car() {
		this(50,20);
		System.out.println("Car --- const...");
	}
	
	public Car(int a ) {
		System.out.println("Car --- const..." +a);
	}
	public Car(int a , int b) {
		System.out.println("Car --- const..." + (a + b));
	}
	
	public void displayInfo() {
		System.out.println("displayinfo --Car");
	}
}
