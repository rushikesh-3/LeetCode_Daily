class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n=nums.length;
        if(n==1 || k==1) return nums;
        int[] arr=new int[n-k+1];
        int cnt=1;
        for(int i=1;i<n;i++){
            if(nums[i-1]+1==nums[i]){
                cnt++;
            }else{
                cnt=1;
            }
            if(i>=k-1){
                if(cnt>=k){
                    arr[i-k+1]=nums[i];
                }
                else{
                    arr[i-k+1]=-1;
                }
            }
        }
        return arr;
    }
}