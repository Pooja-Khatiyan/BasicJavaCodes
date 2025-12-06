package programForInterview;

public class ObjectRefExchange {
	String name;
	int age;

	public static void main(String[] args) {
		ObjectRefExchange u1 = new ObjectRefExchange();
		u1.name = "Pooja";
		u1.age = 35;
		
		
		ObjectRefExchange u2 = new ObjectRefExchange();
		u2.name = "Anshul";
		u2.age = 38;
		
		
		ObjectRefExchange u3 = new ObjectRefExchange();
		u3.name = "Chuuha";
		u3.age = 8;
		
		System.out.println(u1.name + " " + u1.age);
		System.out.println(u2.name + " " + u2.age);
		System.out.println(u3.name + " " + u3.age);

		System.out.println("-------- u1 = u2-----------");
		u1 = u2 ;
		
		System.out.println(u1.name + " " + u1.age);//Anshul
		System.out.println(u2.name + " " + u2.age);//Anshul
		System.out.println(u3.name + " " + u3.age);//Chuuha
		
		
		System.out.println("-------- u2 = u3-----------");
		u2 = u3 ;
		
		System.out.println(u1.name + " " + u1.age);//Anshul
		System.out.println(u2.name + " " + u2.age);//Chuuha
		System.out.println(u3.name + " " + u3.age);//Chuuha
		
		System.out.println("-------- u3 = u1-----------");
		u3 = u1 ;
		
		System.out.println(u1.name + " " + u1.age);//Anshul
		System.out.println(u2.name + " " + u2.age);//Chuuha
		System.out.println(u3.name + " " + u3.age);//Anshul

	}

}
