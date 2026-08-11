class Solution {
    public int[] getAverages(int[] nums, int k) {
        int n=nums.length;
        if(k<1) return nums;
        
        int[] ans=new int[n];
        Arrays.fill(ans,-1);

        long[] pre=new long[n+1];
        if(2*k+1>n) return ans;

        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+nums[i];
        }

        for(int i=k;i<(n-k);i++){
            long sum=pre[i+k+1]-pre[i-k];
            ans[i]=(int)(sum/(2*k+1));
        }

        return ans;
    }
}