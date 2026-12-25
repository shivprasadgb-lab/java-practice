public class ArraysBasics {

	public static void main(String[] args) {
		int[] marks = { 70, 75, 80, 90 }; // Declare array for marks
		String[] browsers = new String[3];
		browsers[0] = "Chrome";
		browsers[1] = "Edge";
		browsers[2] = "Firefox";
		System.out.println(marks.length);
		System.out.println(marks[2]);
		System.out.println(browsers[0]);
		// Normal for loop: print marks using the index
		for (int i = 0; i < marks.length; i++) {
			System.out.println(marks[i]);
		}
		// For-each loop: print each browser
		for (String b : browsers) {
			System.out.println(b);
		}
	}
}