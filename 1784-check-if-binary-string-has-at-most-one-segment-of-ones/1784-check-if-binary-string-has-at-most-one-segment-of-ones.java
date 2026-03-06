class Solution {
    public boolean checkOnesSegment(String s) {
        int cnt=0,one=0;
        boolean flag=true;
        for(char ch:s.toCharArray()){
            if(flag && ch=='1'){
                cnt++;
            }
            else{
                flag=false;
            }

            if(ch=='1') one++;
        }

        return cnt==one;
    }
}