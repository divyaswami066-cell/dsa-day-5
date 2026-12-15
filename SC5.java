public class SC5 {
    public static void main(String[] args) {
        int[] arr = {5, -1, 4, -3, 2};
        int maxSum = Integer.MIN_VALUE;
        for (int len1 = 1; len1 < arr.length; len1++) {
            for (int start1 = 0; start1 + len1 <= arr.length; start1++) {
                int sum1 = 0;
                for (int i = start1; i < start1 + len1; i++) sum1 += arr[i];
                for (int len2 = 1; len2 < arr.length; len2++) {
                    if (len1 == len2) continue;
                    for (int start2 = 0; start2 + len2 <= arr.length; start2++) {
                        if (start2 < start1 + len1 && start1 < start2 + len2) continue;
                        int sum2 = 0;
                        for (int i = start2; i < start2 + len2; i++) sum2 += arr[i];
                        maxSum = Math.max(maxSum, sum1 + sum2);
                    }
                }
            }
        }
        System.out.println("Maximum sum = " + maxSum);
    }
}
