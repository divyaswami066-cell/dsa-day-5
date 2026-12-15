import java.util.HashSet;

public class SB7 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4, bestStart = 0, maximumDistinct = -1;
        for (int i = 0; i <= arr.length - k; i++) {
            HashSet<Integer> values = new HashSet<>();
            for (int j = i; j < i + k; j++) values.add(arr[j]);
            if (values.size() > maximumDistinct) {
                maximumDistinct = values.size();
                bestStart = i;
            }
        }
        System.out.println("Maximum distinct elements = " + maximumDistinct);
        for (int i = bestStart; i < bestStart + k; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}
