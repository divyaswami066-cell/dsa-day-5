public class CM8 {
    public static void main(String[] args) {

        int[] arr = {1, 2, -1, 2, -5, 3, 4};

        int n = arr.length;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        int currentSum = arr[0];
        leftMax[0] = arr[0];

        for (int i = 1; i < n; i++) {

            currentSum = Math.max(arr[i], currentSum + arr[i]);

            leftMax[i] = Math.max(leftMax[i - 1], currentSum);
        }

        currentSum = arr[n - 1];
        rightMax[n - 1] = arr[n - 1];

        for (int i = n - 2; i >= 0; i--) {

            currentSum = Math.max(arr[i], currentSum + arr[i]);

            rightMax[i] = Math.max(rightMax[i + 1], currentSum);
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n - 1; i++) {

            int sum = leftMax[i] + rightMax[i + 1];

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum Sum of Two Subarrays = " + maxSum);
    }
}