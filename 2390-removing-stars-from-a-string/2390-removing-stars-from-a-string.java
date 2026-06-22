class Solution {
    public String removeStars(String s) {
        Stack<Character> st=new Stack<>();

        for(int i=0;i<s.length();i++){
            if(!st.isEmpty() && s.charAt(i)=='*'){
                st.pop();
                continue;
            } 
            if(s.charAt(i)=='*') continue;
            st.push(s.charAt(i));
        }

        StringBuilder sb=new StringBuilder();
        for(Character ch :st){
            sb.append(ch);
        }

        return sb.toString();
    }
}