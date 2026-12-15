public class SC8 {
    public static void main(String[] args) {
        int[] arr = {1, 2, -1, 2, -5, 3, 4};
        int k = 2;
        int[][] dp = new int[arr.length][k + 1];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j <= k; j++) dp[i][j] = Integer.MIN_VALUE / 2;
        }
        dp[0][0] = arr[0];
        if (arr[0] < 0 && k >= 1) dp[0][1] = 0;
        int maxSum = dp[0][0];
        for (int j = 1; j <= k; j++) maxSum = Math.max(maxSum, dp[0][j]);
        for (int i = 1; i < arr.length; i++) {
            for (int j = 0; j <= k; j++) {
                dp[i][j] = Math.max(arr[i], dp[i - 1][j] + arr[i]);
                if (arr[i] < 0 && j > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j - 1] + 0);
                }
                maxSum = Math.max(maxSum, dp[i][j]);
            }
        }
        System.out.println("Maximum sum = " + maxSum);
    }
}
