class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pre=new long[n];
        int index=-1;
        int mi=Integer.MAX_VALUE;

        pre[0]=nums[0];
        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+nums[i];
        }

        for(int i=0;i<n;i++){
            long st=pre[i]/(i+1);
            long ls=0;

            if(i!=(n-1)){
                ls=(pre[n-1]-pre[i])/(n-i-1);
            }
            long sum=Math.abs(st-ls);
            if(mi>sum){
                mi=(int)sum;
                index=i;
            }
        }
        
        return index;
    }
}