class Solution {
    public int subarrayLCM(int[] nums, int k) {
        int ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            long temp=nums[i];
            if(temp==k) ans++;
            for(int j=i+1;j<n;j++){
                temp=lcm(temp,nums[j]);
                if(temp>k)break;
                if(temp==k){
                    ans++;
                }
            }
        }
        return ans;
    }
    public int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }

    public long lcm(long a,long b){
        return (a/gcd((int)a,(int)b))*b;
    }
}