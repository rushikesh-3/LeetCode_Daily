class Solution {
    int[] dp;
    int[] points;
    public int deleteAndEarn(int[] nums) {
        int max=0;
        for(int num:nums){
            max=Math.max(max,num);
        }

        points =new int[max+1];

        for(int num:nums){
            points[num]+=num;
        }
        dp = new int[max+1];
        Arrays.fill(dp,-1);
        return solve(0,max);
    }
    public int solve(int idx,int max){

        if(idx>max) return 0;

        if(dp[idx]!=-1) return dp[idx];

        int notpick=solve(idx+1,max);
        int pick=points[idx]+solve(idx+2,max);

        return dp[idx]=Math.max(notpick,pick);
    }
}