class Solution {
    public boolean isGoodArray(int[] nums) {
        if(nums.length==1 && nums[0]==1) return true;
        int res=nums[0];

        for(int i=1;i<nums.length;i++){
            res=gcd(res,nums[i]);
            if(res==1)return true;
        }
        return false;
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