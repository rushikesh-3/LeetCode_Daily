class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return helper(nums,k)-helper(nums,k-1);
    }
    public static int helper(int[] nums,int k){
        if(k<0) return 0;
        int n=nums.length;
        int ans=0,left=0;
        HashMap<Integer,Integer> hs=new HashMap<>();
        for(int i=0;i<n;i++){
            hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
            while(hs.size()>k){
               hs.put(nums[left],hs.getOrDefault(nums[left],0)-1);
               if(hs.get(nums[left])==0) hs.remove(nums[left]);
               left++;
            }
            ans+=i-left+1;
        }
        return ans;
    }
}