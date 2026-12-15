import java.util.HashSet;

public class SD2 {
    public static void main(String[] args) {
        int[] arr = {4, 2, -3, 1, 6};
        int sum = 0;
        HashSet<Integer> prefixes = new HashSet<>();
        prefixes.add(0);
        boolean found = false;
        for (int value : arr) {
            sum += value;
            if (prefixes.contains(sum)) {
                found = true;
                break;
            }
            prefixes.add(sum);
        }
        System.out.println("Contains zero-sum subarray = " + found);
    }
}
