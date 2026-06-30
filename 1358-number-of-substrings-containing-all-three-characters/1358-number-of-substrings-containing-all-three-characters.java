class Solution {
    public int numberOfSubstrings(String s) {
        int ans=0;
        int fre[]=new int[26];
        int n=s.length();
        int left=0;
        for(int i=0;i<n;i++){
            fre[s.charAt(i)-'a']++;
            while(fre[0]>0 && fre[1]>0 && fre[2]>0){
                ans+=(n-i);
                fre[s.charAt(left)-'a']--;
                left++;
            }
            
        }
        return ans;
    }
}