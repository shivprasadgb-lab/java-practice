package Collection1;

import java.util.ArrayList;
import java.util.List;

public class ListPractice {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		System.out.println("List print before adding " + list);
		list.add(10); // adding integer in list
		list.add(20);
		list.add(52);
		list.add(87);
		list.add(15);
		System.out.println("List print after adding " + list); // print list=[10, 20, 52, 87, 15]
		System.out.println("Size of given Array List " + list.size()); // print size of given array
		System.out.println("Present element on 0 index of given Array List " + list.get(0)); // print index 0

	}
}
