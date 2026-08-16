class Solution {
    Boolean[][] dp;
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i:nums)sum+=i;
        if (sum % 2 != 0)
    return false;
        dp=new Boolean[n][sum+1];
        return helper(0,0,nums,sum);
    }
    private boolean helper(int i,int sum,int[] nums,int target){
        int n=nums.length;
        if(i>=n) return (target-sum)==sum?true:false;
        if((target-sum)==sum) return true;
        if(dp[i][sum]!=null)return dp[i][sum];
        boolean not=helper(i+1,sum,nums,target);
        boolean take=helper(i+1,sum+nums[i],nums,target);

        return dp[i][sum]=not||take;
    }
}