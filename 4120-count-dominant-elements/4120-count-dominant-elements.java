class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;

        if(n==1) return 1;
        if(n==2 && nums[0]==nums[1]) return 2;

        int cnt=0;

        if(nums[0]>=nums[1]) cnt++;

        for(int i=1;i<n-1;i++){
            double num=(nums[i-1]+nums[i+1])/2.0;
            if(num<=nums[i]) cnt++;
        }

        if(nums[n-1]>=nums[n-2]) cnt++;
        return cnt;
    }
}