public class SB6 {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 7, 2};
        int k = 3, x = 8, count = 0;
        for (int i = 0; i <= arr.length - k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) sum += arr[j];
            if (sum > x) count++;
        }
        System.out.println("Count = " + count);
    }
}
