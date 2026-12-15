public class BM9 {
    
    public static void main(String[] args) {

        int[] arr = {-1, -2, 3, -4, -5};
        int n = arr.length;

        int start = -1;
        int end = -1;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                int count = 0;

                for (int k = i; k <= j; k++) {

                    if (arr[k] < 0) {
                        count++;
                    } else {
                        break;
                    }
                }

                if (count == j - i + 1) {
                    if (count > maxLength) {
                        maxLength = count;
                        start = i;
                        end = j;
                    }
                }
            }
        }

        System.out.println("Longest Length = " + maxLength);
        System.out.println("Starting Index = " + start);
        System.out.println("Ending Index = " + end);

        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }

}
