
public class LargestOfThreeNumbers {

	public static void main(String[] args) {
		int a = 40, b = 50, c = 60;
		if (a >= b && a >= c) {
			System.out.println("a " + a);
		} else {
			if (b >= c && b >= a) {
				System.out.println("b " + b);
			} else {
				System.out.println("c " + c);
			}
//			System.out.println("Largest: " + Math.max(a, Math.max(b, c))); we can use this line also
		}
	}
}