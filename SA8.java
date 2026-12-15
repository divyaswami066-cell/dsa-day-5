public class SA8 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 2};
        System.out.println("Subarrays with equal first and last elements:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print("[");
                    for (int k = i; k <= j; k++) {
                        System.out.print(arr[k] + (k == j ? "" : ", "));
                    }
                    System.out.println("]");
                }
            }
        }
    }
}
