class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;

        int[] dp=new int[amount+1];
        Arrays.fill(dp,-1);
        int ans=helper(coins,amount,dp);
        return ans==Integer.MAX_VALUE?-1:ans;
    }
    private int helper(int[] coins,int target,int[] dp){

        if(target==0) return 0;

        if(target<0){
            return Integer.MAX_VALUE;
        }
        
        if(dp[target]!=-1) return dp[target];
        int take=Integer.MAX_VALUE;

        for(int coin:coins){
            int temp=helper(coins,target-coin,dp);
            if(temp!=Integer.MAX_VALUE){
                take=Math.min(temp+1,take);
            }

        }
        return dp[target]=take;
    }
}