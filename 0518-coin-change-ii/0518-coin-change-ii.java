class Solution {
    Integer dp[][];
    public int change(int amount, int[] coins) {
        int n=coins.length;
        dp=new Integer[n][amount+1];
        return solve(0,amount,coins);
    }
    private int solve(int i,int target,int[] coins){
        int n=coins.length;
        if(target==0) return 1;
        if(i==coins.length) return 0;
        
        if(dp[i][target]!=null)return dp[i][target];

        int not=solve(i+1,target,coins);
        int take=0;
        if(coins[i]<=target){
            take=solve(i,target-coins[i],coins);
        }
        return dp[i][target]=take+not;
    }
}