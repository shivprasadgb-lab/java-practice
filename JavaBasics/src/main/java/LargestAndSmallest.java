public class LargestAndSmallest {
    public static void main(String[] args) {
        int[] arr = { 45, 12, 78, 33, 90 };
        int max = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Largest Number: " + max);
        System.out.println("Smallest Number: " + min);
    }
}