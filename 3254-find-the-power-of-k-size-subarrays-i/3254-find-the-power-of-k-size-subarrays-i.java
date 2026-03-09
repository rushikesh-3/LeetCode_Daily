class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int n=nums.length;
        int[] arr=new int[n-k+1];
        int a=0;
        for(int i=0;i<=n-k;i++){
            boolean flag=false;
            for(int j=i+1;j<k+i;j++){
                if(nums[j]!=nums[j-1]+1){
                    flag=true;
                    break;
                }
            }
            if(flag!=true){
                arr[a]=nums[i+k-1];
            }
            else{
                arr[a]=-1;
            }
            a++;
        }
        
        return arr;
    }
}