import java.util.HashMap;

public class SD5 {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 1, 0};
        int difference = 0, longest = 0;
        HashMap<Integer, Integer> firstIndex = new HashMap<>();
        firstIndex.put(0, -1);
        for (int i = 0; i < arr.length; i++) {
            difference += arr[i] == 0 ? -1 : 1;
            if (firstIndex.containsKey(difference)) {
                longest = Math.max(longest, i - firstIndex.get(difference));
            } else {
                firstIndex.put(difference, i);
            }
        }
        System.out.println("Longest length = " + longest);
    }
}
