import java.util.*;

class Solution {
    public int[] sortByBits(int[] arr) {

        List<int[]> list = new ArrayList<>();

        for (int num : arr) {
            list.add(new int[]{num, Integer.bitCount(num)});
        }

        Collections.sort(list, (a, b) -> {
            if (a[1] != b[1]) {
                return a[1] - b[1];
            }
            return a[0] - b[0];
        });

        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = list.get(i)[0];
        }

        return result;
    }
}