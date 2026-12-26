package Collection1;

import java.util.HashMap;
import java.util.Map;

public class TryMap {

	public static void main(String[] args) {
		Map<String, String> user = new HashMap<>();
		user.put("username", "shiv");
		user.put("password", "admin@123");
		user.put("city", "pune");
		System.out.println(user);
		System.out.println(user.size());
		System.out.println(user.get("username"));
		System.out.println(user.get("email"));
		user.put("city", "Mumbai");
		System.out.println(user + " After city changed");
		if(user.containsKey("password")) {                          // result is thrown away
		System.out.println("In user password is present");       // prints the map, not true/false
		user.remove("password");
		}
		for (String k : user.keySet()) {
		    System.out.println(k + " -> " + user.get(k));
		}
		}

}
