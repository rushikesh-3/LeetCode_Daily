class Solution {
    public boolean canPartitionGrid(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        long total = 0;
        for (int[] row : grid) {
            for (int val : row) total += val;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sum += grid[i][j];
            }
            if (sum * 2 == total) return true; 
        }

        long s = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                s += grid[j][i]; 
            }
            if (s * 2 == total) return true; 
        }

        return false;
    }
}