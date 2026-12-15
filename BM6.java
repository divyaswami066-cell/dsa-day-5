public class BM6 {
  
    
    public static void main(String[] args) {

        int[] arr = {1, 2, 3,4,5};
        int k=3;
        int n = arr.length;

        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i <= n-k; i++) {
             int sum = 0;

            for (int j = i; j < i+k; j++) {

               

                sum+=arr[j];

                
            }
            minSum = Math.min(minSum, sum);
        }

        System.out.println("Minimum Subarray Sum = " + minSum);
    }
}



