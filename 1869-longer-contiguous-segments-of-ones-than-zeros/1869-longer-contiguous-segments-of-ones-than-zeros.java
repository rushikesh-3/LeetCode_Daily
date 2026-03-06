class Solution {
    public boolean checkZeroOnes(String s) {
        int one=0,zero=0,ans1=0,ans2=0;

        for(char ch:s.toCharArray()){
            if(ch=='1') {
                one++;
                zero=0;
            }
            else{
                zero++;
                one=0;
            } 

            ans1=Math.max(ans1,one);
            ans2=Math.max(ans2,zero);
        }

        return ans1>ans2;
    }
}