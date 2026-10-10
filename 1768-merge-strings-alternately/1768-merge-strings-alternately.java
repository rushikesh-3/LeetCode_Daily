class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb=new StringBuilder();
        int n=word1.length();
        int m=word2.length();
        int left=0,right=0;
        
        while(left<n && right<m){
            sb.append(word1.charAt(left));
            sb.append(word2.charAt(right));
            left++;
            right++;
        }

        while(left<n){
            sb.append(word1.charAt(left));
            left++;
        }

        while(right<m){
            sb.append(word2.charAt(right));
            right++;
        }

        return sb.toString();
    }
}