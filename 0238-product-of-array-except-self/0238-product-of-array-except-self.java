class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int cnt=0;

        int sum=0;
        long pro=1;

        for(int num:nums){
            if(num==0){
                cnt++;
            }
            else{
                pro=pro*num;
            }
        }
        int[] ans=new int[n];

        if(cnt>1) return ans;
        
        if(cnt==1){
            for(int i=0;i<n;i++){
                if(nums[i]==0){
                    ans[i]=(int)pro;
                }
            }
            return ans;
        }

         for(int i=0;i<n;i++){
            ans[i]=(int)pro/nums[i];
         }
         return ans;
    }
} 