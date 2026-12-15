public class SC6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 2, 6, 7, 5, 1};
        int k = 2, maxSum = Integer.MIN_VALUE;
        for (int s1 = 0; s1 + k <= arr.length; s1++) {
            int sum1 = 0;
            for (int i = s1; i < s1 + k; i++) sum1 += arr[i];
            for (int s2 = s1 + k; s2 + k <= arr.length; s2++) {
                int sum2 = 0;
                for (int i = s2; i < s2 + k; i++) sum2 += arr[i];
                for (int s3 = s2 + k; s3 + k <= arr.length; s3++) {
                    int sum3 = 0;
                    for (int i = s3; i < s3 + k; i++) sum3 += arr[i];
                    maxSum = Math.max(maxSum, sum1 + sum2 + sum3);
                }
            }
        }
        System.out.println("Maximum sum = " + maxSum);
    }
}
