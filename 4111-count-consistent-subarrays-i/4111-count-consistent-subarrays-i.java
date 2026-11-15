class Solution {
    public int countConsistent(int[] nums) {
        int n=nums.length;
        int ans=n;

        for(int i=0;i<n;i++){
            int min=nums[i];
            int bit=nums[i];
            for(int j=i+1;j<n;j++){
                bit=(bit & nums[j]);
                min=Math.min(min,nums[j]);
                if(min==bit) ans++;
            }
        }
        return ans;
    }
}