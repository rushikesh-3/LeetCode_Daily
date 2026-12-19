class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        int m=words.length;
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<m;i++){
            sb.append(words[i]);
            if(sb.length()==n){
                return s.equals(sb.toString());
            }
        }
        return false;
    }
}