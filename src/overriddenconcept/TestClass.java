package overriddenconcept;

public class TestClass {

	public static void main(String[] args) {
		BMW b = new BMW();
		//b.Stop();
		
		Car c = new BMW();
		c.Start();
		c.Stop();
	}

}
