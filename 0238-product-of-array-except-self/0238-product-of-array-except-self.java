class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n=nums.length;

        int cnt=0,idx=-1;
        long total=1;
        int[] ans=new int[n];
        Arrays.fill(ans,0);

        for(int i=0;i<n;i++){
            if(nums[i]==0){
                cnt++;
                idx=i;
                if(cnt==2) return ans;
                continue;
            }else{
                total*=nums[i];
            }
        }

        if(idx!=-1){
            ans[idx]=(int)total;
        }else{
            for(int i=0;i<n;i++){
                ans[i]=(int)total/nums[i];
            }
        }

        return ans;
    }
}