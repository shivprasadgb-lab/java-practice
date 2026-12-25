package Collection1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Loop {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(10); // adding integers to the list
		list.add(20);
		list.add(52);
		list.add(87);
		list.add(15);

		int max = list.get(0);
		int sum = 0;
		for (int n : list) {
			if (n > max) {
				max = n;
			}
			sum = sum + n;
		}
		System.out.println("Largest: " + max); // label added
		System.out.println("Sum: " + sum); // label added

		// contains() already returns true/false, so no if/else is needed
		System.out.println("Contains 87: " + list.contains(87));

		// FIX: remove by VALUE (20), not by index
		list.remove(Integer.valueOf(20));
		System.out.println("After remove 20 " + list);

		Collections.sort(list);
		System.out.println("After Sort " + list);
	}
}