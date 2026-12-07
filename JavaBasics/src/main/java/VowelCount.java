public class VowelCount {
	public static void main(String[] args) {
		String A = "Automation Testing";
		A = A.toLowerCase();
		int count = 0;
		for (int i = 0; i < A.length(); i++) {
			char ch = A.charAt(i);
			if ("aeiou".indexOf(ch) != -1) {
				count++;
			}
		}
        System.out.println("Total vowels = " + count);       
	}
}