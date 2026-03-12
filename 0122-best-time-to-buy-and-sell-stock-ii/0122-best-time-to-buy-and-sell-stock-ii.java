class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;

        int dp[] = new int [n];

        dp[0]=prices[0];
        int ans=0;

        for(int i=1;i<n;i++){
            dp[i-1]=(prices[i]-prices[i-1])>0?(prices[i]-prices[i-1]):0;
            ans+=dp[i-1];
        }

        return ans;
    }
}