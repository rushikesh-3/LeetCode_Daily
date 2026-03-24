class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int cnt=0,ans=0,left=0;

        for(int i=0;i<n;i++){
            if(nums[i]==0) cnt++;

            while(cnt>k){
                if(nums[left]==0) cnt--;
                left++;
            }
            ans=Math.max(ans,i-left+1);
        }
        return ans;
    }
}