class Solution {
    static long dp[];
    public long mostPoints(int[][] nums) {
        int n=nums.length;
        dp=new long[n];
        Arrays.fill(dp,-1);
        return solve(nums,0);
    }

    static long  solve(int[][] nums,int i){
        int n=nums.length;
        if(i>=n) return 0;

        if(dp[i]!=-1) return dp[i];

        long pick=solve(nums,i+1);

        int next=i+nums[i][1]+1;
        long take=nums[i][0]+solve(nums,next);
        return dp[i]=Math.max(take,pick);
    }
}