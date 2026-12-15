public class SB5 {
    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        for (int i = 0; i <= arr.length - k; i++) {
            int minimum = arr[i];
            for (int j = i + 1; j < i + k; j++) minimum = Math.min(minimum, arr[j]);
            System.out.print(minimum + " ");
        }
        System.out.println();
    }
}
