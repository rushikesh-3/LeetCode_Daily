class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)return nums[0];

        
        // int dp[]=new int[n+1];
        // dp[0]=nums[0];
        // dp[1]=Math.max(nums[0],nums[1]);
        // for(int i=2;i<n-1;i++){
        //     dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        // }

        int n1=solve(nums,1,n-1);
        int n2=solve(nums,0,n-2);
        return Math.max(n1,n2);
    }
    private int solve(int[] nums,int start,int end){
        if(end==start) return nums[start];
        int[] dp=new int[nums.length];
        
        dp[start]=nums[start];
        dp[start+1]=Math.max(dp[start],nums[start+1]);

        for(int i=start+2;i<=end;i++){
            dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        }

        return dp[end];
    }
}