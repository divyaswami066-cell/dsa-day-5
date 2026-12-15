public class BM4 {
    
    public static void main(String[] args) {
        int arr[]={1,-2,3};
        int n=arr.length;
        int count=0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++){
                sum+=arr[j];
                
                if(sum<0){
                    count++;
                }
                
            }
    }
    System.out.println("positive sum:"+count);
}}


