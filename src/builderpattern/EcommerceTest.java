package builderpattern;

public class EcommerceTest {

	public static void main(String[] args) {
		Ecommerce e = new Ecommerce();
		e.login("7668034397", 123)
		    .search("men shirt", "white")
		       .addToCart("denim white shirt" , 2)
		          .doPayment("7884 8747 8999 9999", 123)
		            .getBill()
		                .logout();
	}

}
