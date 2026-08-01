class Solution {
    public int countValidPrefixes(String s) {
        int c0=0;
        int c1=0;
        int ans=0;
        for(char ch:s.toCharArray()){
            if(ch=='1'){
                c1++;
            }else{
                c0++;
            }
            if(Math.abs(c0-c1)<=1){
                ans++;
            }
        }
        return ans;
    }
}