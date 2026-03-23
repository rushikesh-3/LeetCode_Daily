class Solution {
    Long dp[][][];
    public int maxProductPath(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        
        dp=new Long [n][m][2];

        long[] res=solve(0,0,grid);
        if(res[0]<0) return -1;
        return (int)(res[0]%1000000007);
    }

    public long[] solve(int i,int j,int[][] grid){
        int n=grid.length;
        int m=grid[0].length;

        if(i==n-1 && j==m-1) return new long[]{grid[i][j],grid[i][j]};

        if(dp[i][j][0]!=null) return new long[]{dp[i][j][0], dp[i][j][1]};

        long min=Long.MAX_VALUE;
        long max=Long.MIN_VALUE;

        if(j+1<m){
            long[] res=solve(i,j+1,grid);
            long a=res[0]*grid[i][j];
            long b=res[1]*grid[i][j];
            max=Math.max(max,Math.max(a,b));
            min=Math.min(min,Math.min(a,b));
        }

        if(i+1<n){
            long[] res=solve(i+1,j,grid);
            long a=res[0]*grid[i][j];
            long b=res[1]*grid[i][j];
            max=Math.max(max,Math.max(a,b));
            min=Math.min(min,Math.min(a,b));
        }

        dp[i][j][0]=max;
        dp[i][j][1]=min;
        return new long[]{max,min};
    }
}