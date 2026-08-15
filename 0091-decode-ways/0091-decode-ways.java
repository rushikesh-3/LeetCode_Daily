class Solution {
    public int numDecodings(String s) {
        int n=s.length();
        if(s.charAt(0)=='0') return 0;
        int[] dp=new int[n+1];
        dp[0]=1;
        dp[1]=1;

        for(int i=1;i<n;i++){
            int cur=s.charAt(i)-'0';
            int pre=s.charAt(i-1)-'0';
            if(cur!=0){
                dp[i+1]=dp[i];
            }
            int num=pre*10+cur;
            if(num>=10 && num<=26){
                dp[i+1]+=dp[i-1];
            }
        }
        return dp[n];
    }
}