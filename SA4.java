public class SA4 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 5, 7};
        long count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) continue;
            for (int j = i; j < arr.length && arr[j] % 2 != 0; j++) count++;
        }
        System.out.println("Subarrays containing only odd numbers = " + count);
    }
}
