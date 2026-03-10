class Solution {
    int[] dp;
    public int rob(int[] nums) {
        int n=nums.length;

        if(n==1)return nums[0];

        dp = new int[n];

        Arrays.fill(dp,-1);

        return solve(0,n-1,nums);
    }

    public int solve(int start , int end , int[] nums){
        if( start > end ) return 0;

        if( dp[start] != -1) return dp[start];

        int pick = nums[start] + solve( start+2 , end , nums);
        int notpick = solve( start+1 , end , nums);

        return dp[start]=Math.max(pick,notpick);
    }
}