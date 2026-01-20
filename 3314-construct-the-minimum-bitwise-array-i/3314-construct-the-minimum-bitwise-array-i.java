class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int[] res=new int[nums.size()];
        int i=0;
        for(int num:nums){
            if(num==2) res[i++]=-1;
            else {
                for(int j=1;j<1000;j++){
                    if(((j)|(j+1))==num) {res[i++]=j;
                    break;}
                }
            }
        }
        return res;
    }
}