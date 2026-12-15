public class CM5 {
    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        int currentMax = arr[0];
        int maxSum = arr[0];

        int currentMin = arr[0];
        int minSum = arr[0];

        int totalSum = arr[0];

        for (int i = 1; i < arr.length; i++) {

            totalSum += arr[i];

            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(arr[i], currentMin + arr[i]);
            minSum = Math.min(minSum, currentMin);
        }

        if (maxSum < 0) {
            System.out.println("Maximum Circular Sum = " + maxSum);
        } else {
            int circularSum = totalSum - minSum;
            System.out.println("Maximum Circular Sum = " +
                    Math.max(maxSum, circularSum));
        }
    }
}