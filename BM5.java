public class BM5 {
    
    public static void main(String[] args) {

        int[] arr = {1, 2, 3,4,5};
        int k=3;
        int n = arr.length;

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i <= n-k; i++) {
             int sum = 0;

            for (int j = i; j < i+k; j++) {

               

                sum+=arr[j];

                
            }
            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("Maximum Subarray Sum = " + maxSum);
    }
}

