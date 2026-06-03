class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n=landStartTime.length;
        int m=waterStartTime.length;

        int ans=Integer.MAX_VALUE;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                int lend=landStartTime[i]+landDuration[i];
                int ws=Math.max(lend,waterStartTime[j]);
                int we=ws+waterDuration[j];

                int wend=waterStartTime[j]+waterDuration[j];
                int ls=Math.max(wend,landStartTime[i]);
                int le=ls+landDuration[i];

                ans=Math.min(ans,Math.min(we,le));
            }
        }
        return ans;
    }
}