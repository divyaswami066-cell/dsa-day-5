import java.util.HashMap;
import java.util.HashSet;

public class SA6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2, 4, 1};
        HashSet<Integer> required = new HashSet<>();
        for (int value : arr) required.add(value);
        HashMap<Integer, Integer> frequency = new HashMap<>();
        int left = 0, shortest = Integer.MAX_VALUE, bestLeft = -1, bestRight = -1;
        for (int right = 0; right < arr.length; right++) {
            frequency.put(arr[right], frequency.getOrDefault(arr[right], 0) + 1);
            while (frequency.size() == required.size()) {
                if (right - left + 1 < shortest) {
                    shortest = right - left + 1;
                    bestLeft = left;
                    bestRight = right;
                }
                frequency.put(arr[left], frequency.get(arr[left]) - 1);
                if (frequency.get(arr[left]) == 0) frequency.remove(arr[left]);
                left++;
            }
        }
        System.out.println("Shortest length = " + shortest);
        for (int i = bestLeft; i <= bestRight; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}
