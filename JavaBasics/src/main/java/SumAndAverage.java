
public class SumAndAverage {

	public static void main(String[] args) {
		int[] arr = { 45, 12, 78, 33, 90 };
		int sum = 0;
		int avr = 0;
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		avr = sum / arr.length;
		System.out.println("Sum of Number: " + sum);
		System.out.println("Average of Number: " + avr);
	}
}