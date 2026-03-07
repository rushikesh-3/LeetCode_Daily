class Solution {
    public int minOperations(String[] logs) {
        int ans=0;

        for(String st:logs){
            if(ans<0) ans=0;
            int cnt=0;
            for(char ch:st.toCharArray()){
                if(ch=='.'){
                    cnt++;
                }
            }
            if(cnt==2){
                ans--;
            }
            else if(cnt==1) continue;
            else{
                ans++;
            }
        }
        return ans<0?0:ans;
    }
}