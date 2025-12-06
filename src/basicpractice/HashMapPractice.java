package basicpractice;

import java.util.HashMap;

public class HashMapPractice {

	public static String userCredential(String role) {
		HashMap<String, String> userinfo = new HashMap<String, String>();
		userinfo.put("Admin", "admin,admin@gmail.com");
		userinfo.put("Buyer", "buyer,buyer@gmail.com");
		userinfo.put("Seller", "seller,seller@gmail.com");
		userinfo.put("Manager", "manager,manager@gmail.com");
		userinfo.put("Employee", "employee,employee@gmail.com");
		return userinfo.get(role);
	}

	public static void main(String[] args) {
		String role = userCredential("Manager");
		String credential[] = role.split(",");
		String userName = credential[0];
		String pwd = credential[1];
		System.out.println(userName + " : "+pwd);

	}

}
