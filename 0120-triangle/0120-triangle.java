class Solution {
    Integer[][] dp;
    public int minimumTotal(List<List<Integer>> ls) {
        int n=ls.size();
        dp=new Integer[n][n];
        return helper(0,0,ls);
    }
    private int helper(int i,int j,List<List<Integer>> ls){
        int n=ls.size();
        int m=ls.get(i).size();

        if(i>=n || j>=m) return Integer.MAX_VALUE;

        if(i==n-1)return ls.get(i).get(j);

        if(dp[i][j]!=null) return dp[i][j];

        return dp[i][j]=ls.get(i).get(j)+Math.min(helper(i+1,j,ls),helper(i+1,j+1,ls));
    }
}