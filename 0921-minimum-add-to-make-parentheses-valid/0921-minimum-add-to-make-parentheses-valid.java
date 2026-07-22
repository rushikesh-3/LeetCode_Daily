class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st=new Stack<>();
        int cnt=0;
        for(char ch:s.toCharArray()){
            if(!st.isEmpty() && st.peek()=='(' && ch==')'){
                st.pop();
                cnt+=2;
            }else{
                st.push(ch);
            }
        }
        return s.length()-cnt;
    }
}