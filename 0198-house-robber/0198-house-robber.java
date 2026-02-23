class Solution {
    static int memo[];
    public int rob(int[] nums) {
        int n=nums.length;
        memo=new int[nums.length+1];
        Arrays.fill(memo,-1);
        return helper(nums,n-1);
    }
    
    static int helper(int[] nums,int n){
        if(n==0) return nums[0];
        if(n<0) return 0;

        if(memo[n]!=-1) return memo[n];

        int left=nums[n]+helper(nums,n-2);
        int right=helper(nums,n-1);

        return (memo[n]=Math.max(left,right)); 
    }
}