class Solution {
    public int subarrayGCD(int[] nums, int k) {
        int cnt=0;

        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            if(num==k)cnt++;
            for(int j=i+1;j<nums.length;j++){
                num=gcd(num,nums[j]);
                if(num==k) cnt++;
                if(num<k) break;
            }
        }
        return cnt;
    }
    public int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}