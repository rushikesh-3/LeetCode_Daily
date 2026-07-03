class Solution {
    public int removeDuplicates(int[] nums) {
        int p1=1;

        int n=nums.length;
        if(n==0) return 0;
        for(int i=1;i<n;i++){
            if(nums[p1-1]!=nums[i]){
                nums[p1++]=nums[i];
            }
        }
        return p1;
    }
}