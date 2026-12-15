import java.util.HashSet;

public class SA7 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2, 4, 1};
        int maximumDistinct = 0, longest = 0, bestLeft = 0, bestRight = -1;
        for (int i = 0; i < arr.length; i++) {
            HashSet<Integer> values = new HashSet<>();
            for (int j = i; j < arr.length; j++) {
                values.add(arr[j]);
                if (values.size() > maximumDistinct) maximumDistinct = values.size();
                if (j - i + 1 > longest) {
                    longest = j - i + 1;
                    bestLeft = i;
                    bestRight = j;
                }
            }
        }
        System.out.println("Maximum distinct elements = " + maximumDistinct);
        for (int i = bestLeft; i <= bestRight; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}
