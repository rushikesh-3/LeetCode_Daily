class Solution {
    public int deleteAndEarn(int[] nums) {
        int max=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int num:nums){
            max=Math.max(max,num);
            hm.put(num,hm.getOrDefault(num,0)+num);
        }

        int[] dp=new int[max+1];
        dp[0]=0;
        dp[1]=hm.getOrDefault(1,0);

        for(int i=2;i<=max;i++){
            dp[i]=Math.max(dp[i-2]+hm.getOrDefault(i,0),dp[i-1]);
        }
        return dp[max];
    }
}