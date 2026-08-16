class Solution {
    public int maximumGap(String skill, String station) {
        int n = skill.length();
        int m = station.length();

        int[] a = new int[n];
        int[] b = new int[n];

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (skill.charAt(i) != station.charAt(j)) {
                j++;
            }

            a[i] = j;
            j++;
        }

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (skill.charAt(i) != station.charAt(j)) {
                j--;
            }

            b[i] = j;
            j--;
        }

        int ans = 0;

        for (int i = 1; i < n; i++) {
            ans = Math.max(ans, b[i] - a[i - 1]);
        }

        return ans;
    }
}