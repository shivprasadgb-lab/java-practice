package ExceptionHandleing;

public class BankTransactions {

	public static void main(String[] args) {
		int trans = 100;
		int count = 0;
		try {
			int average = trans / count;
			System.out.println("Average " + average);
		} catch (ArithmeticException e) {
			System.out.println("No transaction yet");
		} finally {
			System.out.println("Calculation Finished");
		}
		System.out.println("Program continues");
	}
}
