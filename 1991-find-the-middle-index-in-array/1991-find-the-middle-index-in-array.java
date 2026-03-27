class Solution {
    public int findMiddleIndex(int[] nums) {
        int n=nums.length;
        int[] pre=new int[n+2];
        pre[0]=0;
        pre[n+1]=0;
        int sum=0;
        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+nums[i];
            sum+=nums[i];
        }

        for(int i=1;i<=n;i++){
            if(pre[i-1]==(sum-pre[i])) return i-1;
        }
        return -1;
    }
}