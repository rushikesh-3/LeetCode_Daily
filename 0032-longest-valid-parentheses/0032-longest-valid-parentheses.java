class Solution {
    public int longestValidParentheses(String s) {
        int n=s.length();
        Stack<Integer> st=new Stack<>();
        Stack<Character> ss=new Stack<>();
        boolean[] vis=new boolean[n];
        int max=0,cnt=0;
        
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(!st.isEmpty() && !ss.isEmpty() && ss.peek()=='(' && ch==')'){
                vis[st.pop()]=true;
                vis[i]=true;
                ss.pop();
            }else{
                st.push(i);
                ss.push(ch);
            }
        }
        
        for(int i=0;i<n;i++){
            if(vis[i]) cnt++;
            else{
                max=Math.max(max,cnt);
                cnt=0;
            }
        }
        max=Math.max(max,cnt);
        return max;
    }
}