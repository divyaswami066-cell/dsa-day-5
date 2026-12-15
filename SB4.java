public class SB4 {
    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        for (int i = 0; i <= arr.length - k; i++) {
            int maximum = arr[i];
            for (int j = i + 1; j < i + k; j++) maximum = Math.max(maximum, arr[j]);
            System.out.print(maximum + " ");
        }
        System.out.println();
    }
}
