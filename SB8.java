import java.util.HashMap;

public class SB8 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 5, 2, 7, 2, 1};
        int k = 3, left = 0, longest = 0, bestLeft = 0;
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for (int right = 0; right < arr.length; right++) {
            frequency.put(arr[right], frequency.getOrDefault(arr[right], 0) + 1);
            while (frequency.size() > k) {
                int value = arr[left++];
                frequency.put(value, frequency.get(value) - 1);
                if (frequency.get(value) == 0) frequency.remove(value);
            }
            if (right - left + 1 > longest) {
                longest = right - left + 1;
                bestLeft = left;
            }
        }
        System.out.println("Longest length = " + longest);
    }
}
