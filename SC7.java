public class SC7 {
    public static void main(String[] args) {
        int[] arr = {1, -2, 0, 3};
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int[] replaced = arr.clone();
            if (replaced[i] < 0) replaced[i] = 0;
            int current = replaced[0], sum = replaced[0];
            for (int j = 1; j < replaced.length; j++) {
                current = Math.max(replaced[j], current + replaced[j]);
                sum = Math.max(sum, current);
            }
            maxSum = Math.max(maxSum, sum);
        }
        System.out.println("Maximum sum = " + maxSum);
    }
}
