public class SA1 {
    public static void main(String[] args) {
        int[] arr = {1, 12, -5, -6, 50, 3};
        double maxAverage = Double.NEGATIVE_INFINITY;
        int start = 0, end = 0;
        for (int i = 0; i < arr.length; i++) {
            long sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];
                double average = (double) sum / (j - i + 1);
                if (average > maxAverage) {
                    maxAverage = average;
                    start = i;
                    end = j;
                }
            }
        }
        System.out.println("Maximum average = " + maxAverage);
        for (int i = start; i <= end; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}
