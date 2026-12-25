class MinStack {
    public Stack<Integer> st;
    public Stack<Integer> minst;
    public MinStack() {
        st=new Stack<>();
        minst=new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(minst.isEmpty() || minst.peek()>=val){
            minst.push(val);
        }
    }
    
    public void pop() {
        if(st.isEmpty()) return;
        int top=st.pop();
        if(top==minst.peek()){
            minst.pop();
        }
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minst.peek();
    }
}
