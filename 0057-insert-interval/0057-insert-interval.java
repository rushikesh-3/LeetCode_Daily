class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        int n = intervals.length;

        int[][] arr = new int[n + 1][2];

        for (int i = 0; i < n; i++) {
            arr[i] = intervals[i];
        }

        arr[n] = newInterval;

        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        List<int[]> ls = new ArrayList<>();

        int[] pre = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int[] cur = arr[i];

            if (pre[1] >= cur[0]) {
                pre[1] = Math.max(pre[1], cur[1]);
            } else {
                ls.add(pre);
                pre = cur;
            }
        }

        ls.add(pre);

        return ls.toArray(new int[ls.size()][]);
    }
}