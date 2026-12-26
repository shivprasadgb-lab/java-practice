package Collection1;

import java.util.HashSet;
import java.util.Set;

public class TrySet {

	public static void main(String[] args) {
		String[] runs = { "Chrome", "Edge", "Chrome", "Firefox", "Edge", "Chrome" };
		Set<String> uniqueBrowsers = new HashSet<>();
		for (String b : runs) {
			boolean added = uniqueBrowsers.add(b);
			System.out.println(b + " added? " + added);
		}
		System.out.println("Set: " + uniqueBrowsers);
		System.out.println("Set size: " + uniqueBrowsers.size()); // 3

	}

}
