class Solution {
    public boolean isAnagram(String s, String t) {
        int[] ch=new int[26];

        int  n=s.length();
        if(s.length()!=t.length()) return false;

        for(int i=0;i<n;i++){
            ch[s.charAt(i)-'a']++;
        }

        for(int i=0;i<n;i++){
            ch[t.charAt(i)-'a']--;
        }

        for(int i=0;i<25;i++){
            if(ch[i]>0) return false;
        }
        return true;
    }
}