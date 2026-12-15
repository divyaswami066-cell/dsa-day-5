public class SB2 {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 10, 2, 3, 1, 0, 20};
        int k = 4;
        int sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        int bestSum = sum, bestStart = 0;
        for (int i = k; i < arr.length; i++) {
            sum += arr[i] - arr[i - k];
            if (sum < bestSum) {
                bestSum = sum;
                bestStart = i - k + 1;
            }
        }
        System.out.println("Minimum average = " + ((double) bestSum / k));
    }
}
