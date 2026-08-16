class Solution {
    Integer[][] dp;
    int offSet;
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        int total=0;
        for(int i:nums){
            total+=i;
        }
        offSet=total;
        dp=new Integer[n][2*total+1];
        return helper(0,0,nums,target);
    }
    int helper(int i,int sum,int[] nums,int target){
        if(i==nums.length){
            return sum==target?1:0;
        }

        if(dp[i][offSet+sum]!=null)return dp[i][offSet+sum];

        int add=helper(i+1,sum+nums[i],nums,target);
        int sub=helper(i+1,sum-nums[i],nums,target);

        return dp[i][offSet+sum]=add+sub;
    }
}