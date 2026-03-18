class Solution {
    public int longestSubarray(int[] nums) {
        int left=0,ans=0;
        int cnt=0;
        int n=nums.length;
        for(int right=0;right<n;right++){
            if(nums[right]==0){
                cnt++;
            }
            while(cnt>1){
                if(nums[left]==0){
                    cnt--;
                }
                left++;
            }
            
            ans=Math.max(ans,right-left);
           // System.out.print(ans+" ");
        }
        return ans;
    }
}