public class SA3 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 6, 8, 10};
        long count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) continue;
            for (int j = i; j < arr.length && arr[j] % 2 == 0; j++) count++;
        }
        System.out.println("Subarrays containing only even numbers = " + count);
    }
}
