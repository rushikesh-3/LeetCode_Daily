class Solution {
    public String minRemoveToMakeValid(String s) {
        int n=s.length();
        
        Stack<Integer> st=new Stack<>();
        boolean[] vi=new boolean[n];
       // int n=s.length();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);

            if(ch=='('){
                st.push(i);
            }else if(ch==')'){
                if(!st.isEmpty() ){
                    st.pop();
                }else{
                    vi[i]=true;
                }
            }
        }

        while(!st.isEmpty()){
            vi[st.pop()]=true;
        }

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++){
            if(!vi[i]){
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}