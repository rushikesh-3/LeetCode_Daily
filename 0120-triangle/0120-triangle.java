class Solution {
    Integer[][] dp;
    public int minimumTotal(List<List<Integer>> t) {
        int n=t.size();
        dp=new Integer[n][n]; 
        return solve(t,0,0);
    }

    public int solve(List<List<Integer>> t,int i,int j){
        if(i==t.size()-1) return t.get(i).get(j);

        if(dp[i][j]==null){
            dp[i][j]=t.get(i).get(j)+Math.min(solve(t,i+1,j+1),solve(t,i+1,j));
        } 

        return dp[i][j];
    }
}