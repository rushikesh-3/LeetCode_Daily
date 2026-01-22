class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return (goal(nums,k)-goal(nums,k-1));
    }
    public static int goal(int[] nums,int k){
        if(k<0) return 0;
        int n=nums.length;
        int ans=0,left=0;
        int m=0;
        for(int i=0;i<n;i++){
            if(nums[i]%2==1) m++;
            while(m>k){
                if(nums[left]%2==1) m--;
                left++;
            }
            ans=ans+(i-left+1);
        }
        return ans;
    }
}