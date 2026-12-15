import java.util.HashMap;

public class SD4 {
    public static void main(String[] args) {
        int[] arr = {2, 7, 6, 1, 4, 5};
        int k = 3, prefix = 0, count = 0;
        HashMap<Integer, Integer> remainderCount = new HashMap<>();
        remainderCount.put(0, 1);
        for (int value : arr) {
            prefix += value;
            int remainder = prefix % k;
            if (remainder < 0) remainder += k;
            count += remainderCount.getOrDefault(remainder, 0);
            remainderCount.put(remainder, remainderCount.getOrDefault(remainder, 0) + 1);
        }
        System.out.println("Count = " + count);
    }
}
