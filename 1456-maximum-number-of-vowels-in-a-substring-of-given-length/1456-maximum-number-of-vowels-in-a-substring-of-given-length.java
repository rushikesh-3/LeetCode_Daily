class Solution {
    public int maxVowels(String s, int k) {
        int n=s.length();
        int ans=0;
        int cnt=0;
        String st="aeiou";
        for(int i=0;i<k;i++){
            if(st.contains(String.valueOf(s.charAt(i)))){
                cnt++;
            }
        }
        ans=Math.max(ans,cnt);

        for(int i=k;i<n;i++){
            if(st.contains(String.valueOf(s.charAt(i-k)))){
                cnt--;
            }
            if(st.contains(String.valueOf(s.charAt(i)))){
                cnt++;
            }
            ans=Math.max(ans,cnt);
        }
        return ans;
    }
}