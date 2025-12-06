package overriddenconcept;

public class BMW extends Car {
	
	public void enginee() {
		System.out.println("BMW --- enginee");
	}

	@Override
	public void Stop() {
		System.out.println("BMW --- Stop");
	}
}
