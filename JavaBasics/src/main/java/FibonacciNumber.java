public class FibonacciNumber {
	public static void main(String[] args) {
		int terms = 10;
		int a = 0, b = 1;
		for (int i = 1; i <= terms; i++) {
			System.out.print(a + " ");
			int next = a + b; // sum of the last two
			a = b; // a takes b's value
			b = next; // b takes next
		}
	}
}