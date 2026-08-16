class Solution {
    public int minimumTotal(List<List<Integer>> arr) {
        int n=arr.size();
        int[][] dp=new int[n][n];

        dp[0][0]=arr.get(0).get(0);
        int min=Integer.MAX_VALUE;
        for(int i=1;i<n;i++){
            int m=arr.get(i).size();
            for(int j=0;j<m;j++){
                if(j==0){
                    dp[i][j]=dp[i-1][j];
                }else if(j==m-1){
                    dp[i][j]=dp[i-1][j-1];
                }else{
                    dp[i][j]=Math.min(dp[i-1][j],dp[i-1][j-1]);
                }
                dp[i][j]+=arr.get(i).get(j);
            }
        }

        for(int i=0;i<n;i++){
            min=Math.min(min,dp[n-1][i]);
        }
        return min;
    }
}