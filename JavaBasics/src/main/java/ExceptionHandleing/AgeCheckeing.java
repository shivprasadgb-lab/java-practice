package ExceptionHandleing;

public class AgeCheckeing {
	static void checkAge(int age) {
		if (age < 18) {
			throw new IllegalArgumentException("Age below 18");
		}
		System.out.println("Eligible");
	}

	public static void main(String[] args) {
		try {
			checkAge(25);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}

		try {
			checkAge(15);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
}