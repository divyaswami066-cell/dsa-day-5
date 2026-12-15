import java.util.HashMap;

public class SD3 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 2, 7, 1, 9};
        int k = 15, sum = 0, longest = 0;
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (firstIndex.containsKey(sum - k)) {
                int left = firstIndex.get(sum - k) + 1;
                longest = Math.max(longest, i - left + 1);
            }
            if (!firstIndex.containsKey(sum)) firstIndex.put(sum, i);
        }
        System.out.println("Longest length = " + longest);
    }
}
