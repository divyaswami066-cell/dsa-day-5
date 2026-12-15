public class SC4 {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int include = arr[0];
        int exclude = 0;
        int maxSum = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int newInclude = exclude + arr[i];
            int newExclude = Math.max(exclude, include);
            include = newInclude;
            exclude = newExclude;
            maxSum = Math.max(maxSum, Math.max(include, exclude));
        }
        System.out.println("Maximum sum with no adjacent elements = " + maxSum);
    }
}
