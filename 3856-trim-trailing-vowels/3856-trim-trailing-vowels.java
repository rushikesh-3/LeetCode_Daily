class Solution {
    public String trimTrailingVowels(String s) {
        String a="aeiou";
        int n=s.length();
        StringBuilder sb=new StringBuilder(s);

        for(int i=n-1;i>=0;i--){
            if(!a.contains(String.valueOf(s.charAt(i)))){
                break;
            }
            sb.deleteCharAt(i);
        }

        return sb.toString();
    }
}