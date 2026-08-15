class Solution {
    Integer[][] dp;
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        dp=new Integer[n][n];
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            min=Math.min(min,helper(0,i,matrix));
        }
        return min;
    }
    int helper(int i,int j,int[][] arr){
        int n=arr.length;

        if(j<0)return Integer.MAX_VALUE;;
        if(j>=n)return Integer.MAX_VALUE;
        if(n-1==i) return arr[i][j];
        if(dp[i][j]!=null)return dp[i][j];
        int left=helper(i+1,j-1,arr);
        int right=helper(i+1,j+1,arr);
        int down=helper(i+1,j,arr);
        return dp[i][j]=arr[i][j]+Math.min(left,Math.min(right,down));
    }
}