package hashmapconcept;

import java.util.HashMap;

public class HashConcept {

	public static String getUserCredential(String role) {
		HashMap<String, String> userMap = new HashMap<>();
		userMap.put("admin", "admin;admin@1234");
		userMap.put("seller", "seller;seller@1234");
		userMap.put("buyer", "buyer;buyer@1234");
		userMap.put("manager", "manager;manager@1234");
		return userMap.get(role);
	}

	public static void main(String[] args) {
		System.out.println(getUserCredential("manager"));
		String data = getUserCredential("manager");
		String arr[]=data.split(";");
		String userName = arr[0];
		String pwd = arr[1];
		System.out.println("user name is : " + userName);
		System.out.println("password name is : " + pwd);
	}

}
