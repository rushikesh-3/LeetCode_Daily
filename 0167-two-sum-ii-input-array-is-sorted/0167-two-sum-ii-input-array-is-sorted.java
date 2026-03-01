class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;

        int i=0,j=n-1;
        int start=0,end=0;
        while(i<j){
            int sum=nums[i]+nums[j];
            if(sum==target){
                start=i;
                end=j;
                break;
            }
            else if(sum<target){
                i++;
            }
            else j--;
        }

        return new int[]{start+1,end+1};
    }
}