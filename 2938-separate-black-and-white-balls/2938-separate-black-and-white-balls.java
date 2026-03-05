class Solution {
    public long minimumSteps(String s) {
        long cnt=0;
        int ones=0;
        for(char ch:s.toCharArray()){
            if(ch=='1') ones++;
            else cnt+=ones;
        }
        return cnt;
    }
}