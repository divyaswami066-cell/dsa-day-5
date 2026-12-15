public class SB3 {
    public static void main(String[] args) {
        int[] arr = {12, -1, -3, 14, 15, -8, 30};
        int k = 3;
        System.out.print("First negative in each window: ");
        for (int i = 0; i <= arr.length - k; i++) {
            int first = 0;
            for (int j = i; j < i + k; j++) {
                if (arr[j] < 0) {
                    first = arr[j];
                    break;
                }
            }
            if (i > 0) System.out.print(", ");
            System.out.print(first);
        }
        System.out.println();
    }
}
