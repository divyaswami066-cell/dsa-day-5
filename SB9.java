public class SB9 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 2, 7, 6, 1, 8};
        int k = 2, left = 0, oddCount = 0, longest = 0;
        for (int right = 0; right < arr.length; right++) {
            if (arr[right] % 2 != 0) oddCount++;
            while (oddCount > k) {
                if (arr[left++] % 2 != 0) oddCount--;
            }
            longest = Math.max(longest, right - left + 1);
        }
        System.out.println("Longest length = " + longest);
    }
}
