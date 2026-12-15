public class BM2 {
    
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        int n=arr.length;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                min=Math.min(min,sum);
                
            }
        }
        System.out.println("Min Sum with two loops is :"+min);

        

    }
}


