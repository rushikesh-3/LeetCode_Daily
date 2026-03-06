class Solution {
    public boolean backspaceCompare(String s, String t) {
        int n = s.length()-1;
        int m = t.length()-1;
        int i = 0, j = 0;

        StringBuilder sb1 = new StringBuilder();

        while(i <= n){
            if(s.charAt(i) == '#'){
                if(sb1.length() > 0)
                    sb1.deleteCharAt(sb1.length()-1);
            } else {
                sb1.append(s.charAt(i));
            }
            i++;
        }

        StringBuilder sb2 = new StringBuilder();

        while(j <= m){
            if(t.charAt(j) == '#'){
                if(sb2.length() > 0)
                    sb2.deleteCharAt(sb2.length()-1);
            } else {
                sb2.append(t.charAt(j));
            }
            j++;
        }

        return sb1.toString().equals(sb2.toString());
    }
}