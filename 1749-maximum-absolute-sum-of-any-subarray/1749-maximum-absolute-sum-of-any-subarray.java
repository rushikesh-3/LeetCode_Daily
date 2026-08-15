class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n=nums.length;

        int sum1=0,min=Integer.MAX_VALUE,max=Integer.MIN_VALUE,sum2=0;

        for(int i=0;i<n;i++){
            sum1+=nums[i];
            sum2+=nums[i];
            min=Math.min(min,sum1);
            max=Math.max(max,sum2);
            if(sum1>0)sum1=0;
            if(sum2<0)sum2=0;
        }
        return Math.max(max,Math.abs(min));
    }
}