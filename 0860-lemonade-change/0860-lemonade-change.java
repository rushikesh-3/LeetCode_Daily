class Solution {
    public boolean lemonadeChange(int[] nums) {
        int fc=0,tc=0,wc=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==5){
                fc++;
            }else if(nums[i]==10){
                if(fc>0){
                    fc--;
                    tc++;
                }else{
                    return false;
                }
            }else if(nums[i]==20){
                if(tc>0 && fc>0){
                    tc--;
                    fc--;
                }else if(fc>=3){
                    fc-=3;
                }else{
                    return false;
                }
            }
        }

        return true;
    }
}