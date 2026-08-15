class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n=nums.length;

        int sum=0,min=0,max=0;

        for(int i=0;i<n;i++){
            sum+=nums[i];
            min=Math.min(min,sum);
            max=Math.max(max,sum);
        }
        return max-min;
    }
}
