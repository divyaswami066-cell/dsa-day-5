public class BM7 {
    
    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int n = arr.length;
        int start=0;
        int end=0;

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.println(" Subarrays:");
            

            for (int j = i; j < n; j++) {

                int sum = 0;

                for (int k = i; k <= j; k++) {
                    sum += arr[k];
                    if(sum>maxSum){
                        maxSum=sum;
                        start=i;
                        end=j;
                    }
                }

                maxSum = Math.max(maxSum, sum);
            }
        }

        System.out.println("Maximum Subarray Sum = " + maxSum);
        System.out.println("Starting:"+start);
        System.out.println("ending:"+end);
        for(int i=start;i<=end;i++){
            System.out.println(arr[i]+" ");
        }
    }
}

