public class SC3 {
    public static void main(String[] args) {
        int[] arr = {2, -1, 3, -4, 5, -6};
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum = arr[i];
            maxSum = Math.max(maxSum, sum);
            for (int j = i + 1; j < arr.length; j++) {
                if ((arr[j] >= 0) == (arr[j - 1] >= 0)) break;
                sum += arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        System.out.println("Maximum alternating-sign sum = " + maxSum);
    }
}
