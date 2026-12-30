public class FundTransfer {

	public static void main(String[] args) {
		try {
			int Tbal = 7000;
			int Abal = 5000;
			if (Abal >= Tbal) {
				System.out.println("Fund Transfer Successful");
			} else {
				throw new Exception("Insufficient balance");
			} 
		} catch (Exception e) {
			System.out.println("Transaction Failed: " + e.getMessage());
		} finally {
			System.out.println("Please enter new transaction.");
		}
	}
}