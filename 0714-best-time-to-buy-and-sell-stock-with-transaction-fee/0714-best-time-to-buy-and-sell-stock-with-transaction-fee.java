class Solution {
    int dp[][];

    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        dp=new int[n][2];

        for(int[] d:dp){
            Arrays.fill(d,-1);
        }

        return solve(0,0,prices,fee);
    }

    public int solve(int buy,int idx,int[] prices,int fee){

        if(idx>=prices.length) return 0;

        if(dp[idx][buy]!=-1) return dp[idx][buy];
    

        int profit=0;

        if(buy==0){
            int take=-prices[idx]+solve(1,idx+1,prices,fee);
            int skip= solve(0,idx+1,prices,fee);

            profit=Math.max(take,skip);
        }
        else{

            int take=prices[idx]-fee+solve(0,idx+1,prices,fee);
            int skip= solve(1,idx+1,prices,fee);

            profit=Math.max(take,skip);
        }

        return dp[idx][buy]=profit;
    }
}