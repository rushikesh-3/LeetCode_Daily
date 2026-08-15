class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n+1],ans=Integer.MIN_VALUE;
        dp[0]=0;
        for(int i=0;i<n;i++){
            dp[i+1]=Math.max(nums[i],dp[i]+nums[i]);
            ans=Math.max(ans,dp[i+1]);
        }
        return ans;
    }
}