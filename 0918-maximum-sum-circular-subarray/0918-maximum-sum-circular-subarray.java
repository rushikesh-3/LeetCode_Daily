class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n=nums.length;
        int total=0;
        int sum=0,min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            total+=nums[i];
            if(sum<0){
                sum=0;
            }
            sum+=nums[i];
            max=Math.max(sum,max);   
        }

        if(max<0) return max;
        sum=0;

        for(int i=0;i<n;i++){
            sum+=nums[i];
            min=Math.min(min,sum);
            if(sum>0) sum=0;
        }
        return Math.max(max,total-min);
    }
}