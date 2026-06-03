class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int l=solve(landStartTime,landDuration,waterStartTime,waterDuration);
        int w=solve(waterStartTime,waterDuration,landStartTime,landDuration);

        return Math.min(l,w);
    }
    private static int solve(int[] s1,int[] d1,int[] s2, int[] d2){
        int me=Integer.MAX_VALUE;
        for(int i=0;i<s1.length;i++){
            me=Math.min(s1[i]+d1[i],me);
        }

        int ans=Integer.MAX_VALUE;

        for(int i=0;i<s2.length;i++){
            ans=Math.min(ans,Math.max(me,s2[i])+d2[i]);
        }
        return ans;
    }
}