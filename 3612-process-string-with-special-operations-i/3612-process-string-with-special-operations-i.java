class Solution {
    public String processStr(String s) {
        
        StringBuilder sb=new StringBuilder(s);
        StringBuilder ans=new StringBuilder();
        int i=0;
        while(i<s.length()){
            char ch=sb.charAt(0);
            sb.deleteCharAt(0);
            if(ch>='a' && ch<='z'){
                ans.append(ch);
            }else if(ch=='*'){
                if(ans.length()>0){
                    ans.deleteCharAt(ans.length()-1);
                }
            }else if(ch=='#'){
                ans.append(ans);
            }else if(ch=='%'){
                ans=ans.reverse();
            }
            i++;
        }
        return ans.toString();
    }
}