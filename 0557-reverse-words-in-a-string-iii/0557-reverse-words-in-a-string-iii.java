class Solution {
    public String reverseWords(String s) {
        String[] words=s.split("\\s+");

        StringBuilder ans=new StringBuilder();
        for(String word:words){
            StringBuilder sb=new StringBuilder(word);
            sb.reverse();
            ans.append(sb).append(" ");
        }
        ans.deleteCharAt(ans.length()-1);
        return ans.toString();
    }
}