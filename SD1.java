import java.util.HashMap;

public class SD1 {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1};
        int k = 2, sum = 0, count = 0;
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        for (int value : arr) {
            sum += value;
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.put(sum, prefixCount.getOrDefault(sum, 0) + 1);
        }
        System.out.println("Count = " + count);
    }
}
