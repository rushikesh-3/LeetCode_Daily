class MinStack {
    Stack<Integer> s;
    Stack<Integer> st;
    public MinStack() {
        s=new Stack<>();
        st=new Stack<>();
    }
    
    public void push(int value) {
        s.push(value);
        if(st.isEmpty() || value<=st.peek()){
            st.push(value);
        }
    }
    
    public void pop() {
        if(st.peek().equals(s.peek())){
            st.pop();
            s.pop();
        }else{
            s.pop();
        }
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return st.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */