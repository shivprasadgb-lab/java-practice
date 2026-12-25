
public class CountEvenNumber {

	public static void main(String[] args) {
		int[] arr = {45, 12, 78, 33, 90};
		int countodd = 0 , counteven=0;
		for (int i=0; i<arr.length;i++ ) {
			if (arr[i]%2!=0) {
				System.out.println("odd number"+arr[i]);
				countodd++;
			}else {
				System.out.println("Even "+arr[i]);				
				counteven++;
			}
		}
		System.out.println("Total odd number "+ countodd);
		System.out.println("Total Even number "+ counteven);
	}

}
