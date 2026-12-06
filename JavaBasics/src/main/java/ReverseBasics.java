
public class ReverseBasics {
	public static void main(String[] args) {
		String s = "Shiv";
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		System.out.println("Reverse String :" + rev);
		/*
		 * using StringBuilder and reverse function String rev = new
		 * StringBuilder(s).reverse().toString(); System.out.println(rev);
		 */
	}

}
