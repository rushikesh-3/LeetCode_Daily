class Solution {
    Integer[][] dp;
    public int uniquePathsWithObstacles(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;

        dp=new Integer[n][m];

        return helper(0,0,grid);
    }

    private int helper(int i,int j,int[][] arr){
        int n=arr.length;
        int m=arr[0].length;

        if(i>=n || j>=m)return 0;

        if(arr[i][j]==1) return 0;

        if(i==n-1 && j==m-1) return 1;

        if(dp[i][j]!=null)return dp[i][j];

        return dp[i][j]=helper(i+1,j,arr)+helper(i,j+1,arr);
    }
}