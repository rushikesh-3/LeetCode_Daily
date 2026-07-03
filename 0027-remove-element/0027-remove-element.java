class Solution {
    public int removeElement(int[] nums, int val) {

        int n=nums.length;
        int p1=0,p2=n-1;
        while(p1<=p2){
            if(nums[p2]==val){
                p2--;
            }else if(nums[p1]==val){
                nums[p1]=nums[p2];
                nums[p2]=val;
                p1++;
                p2--;
            }else{
                p1++;
            }
        }
        return p1;
    }
}