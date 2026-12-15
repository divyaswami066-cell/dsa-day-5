public class SA5 {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 6, 8, 9};
        int longest = 1, current = 1, start = 0, bestStart = 0;
        for (int i = 1; i < arr.length; i++) {
            if ((arr[i] % 2) != (arr[i - 1] % 2)) {
                if (current == 1) start = i - 1;
                current++;
            } else {
                current = 1;
                start = i;
            }
            if (current > longest) {
                longest = current;
                bestStart = start;
            }
        }
        System.out.println("Longest alternating subarray length = " + longest);
        for (int i = bestStart; i < bestStart + longest; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}
