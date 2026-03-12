class Solution {
    int[] dp;
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;

        dp=new int[amount+1];
        Arrays.fill(dp,-2);
        return solve(coins,amount);
    }

    public int solve(int[] coins,int amount){
        if(amount==0) return 0;
        
        if(amount<0) return -1;

        if(dp[amount] != -2) return dp[amount];

        int min =Integer.MAX_VALUE;

        for(int coin : coins){
            int res=solve(coins,amount-coin);
            if(res>=0){
                min=Math.min(min,res+1);
            }
        }

        dp[amount]=(min==Integer.MAX_VALUE)?-1:min;

        return dp[amount];
    }
}