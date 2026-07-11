class Solution {
    public int minOperations(String[] logs) {
        int ans=0;

        for(String s:logs){
            if(s.charAt(0)!='.'){
                ans++;
            }else if(s.charAt(0)=='.' && s.charAt(1)=='.'){
                if(ans>0)ans--;
            }
        }
        return ans;
    }
}