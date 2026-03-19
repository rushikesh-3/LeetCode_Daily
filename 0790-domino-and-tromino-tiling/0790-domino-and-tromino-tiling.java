class Solution {
    public int numTilings(int n) {
        int mod=1000000007;
        if(n==1) return 1;
        if(n==2) return 2;
        if(n==3) return 5;
        int a=1;
        int b=2;
        int c=5;
        int ans=0;
        for(int i=4;i<=n;i++){
            ans=((2*c)%mod+a)%mod;
            a=b;
            b=c;
            c=ans;
        }
        return ans;
    }
}