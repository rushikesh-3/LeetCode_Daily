class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int inc=1,mm=1;  


        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<nums[i]){
                inc++;
            }else{
                mm=Math.max(mm,inc);
                inc=1;
            }
        }
        mm=Math.max(mm,inc);
        inc=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]>nums[i]){
                inc++;
            }else{
                mm=Math.max(mm,inc);
                inc=1;
            }
        }
        mm=Math.max(mm,inc);
        return mm;
    }
}