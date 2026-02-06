class Solution {
    public int minRemoval(int[] nums, int k) {
        int n=nums.length;
        Arrays.sort(nums);
        
        int left=0,ans=0;

        for(int i=0;i<n;i++){

            while(nums[i]>(float)nums[left]*k ){
                left++;
            }
            ans=Math.max(ans,i-left+1);
        }

        
        return n-ans;
    }
}