package builderpattern;

public class Ecommerce {
	
	public Ecommerce login(String userName ,String password) {
		System.out.println("User is logged in... " + userName + " , " + password);
		return this;
	}
	
	public Ecommerce login(String number , int otp) {
		System.out.println("User logged in with number and otp : " + number + " , " + otp );
		return this;
	}
	
	public Ecommerce search(String productName ) {
		System.out.println("Enter product name : " + productName);
		return this;
	}

	public Ecommerce search(String productName , String color) {
		System.out.println("Enter product name and color : " + productName + " , " + color);
		return this;
	}
	
	public Ecommerce addToCart (String productName) {
		System.out.println("Enter product name : " + productName);
		return this;
	}

	public Ecommerce addToCart(String productName , int count) {
		System.out.println("Select the product with count : " + productName + " , " + count);
		return this;
	}
	
	public Ecommerce doPayment(String debitCardNumber , int cvv) {
		System.out.println("Enter the card number : " + debitCardNumber + " , " + cvv);
		return this;
	}
	
	public Ecommerce getBill() {
		System.out.println("generate the bill...");
		return this;
	}
	
	public Ecommerce logout() {
		System.out.println("log out from the application...");
		System.out.print("Thanks for visiting our site... Happy shopping... keep smiling :) ");
		return this;
	}
}
