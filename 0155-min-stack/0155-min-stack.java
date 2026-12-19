class MinStack {
    List<Integer> st;
    int top;
    Deque<Integer> dq;
    int min;

    public MinStack() {
        st=new ArrayList<>();
        top=-1;
        dq=new ArrayDeque<>();
        min=(int)1e9;
    }
    
    public void push(int value) {
        if(st.isEmpty()){
            dq.offerFirst(value);
            min=value;
        }else{
            int t=dq.peekFirst();
            if(value<=t){
                dq.offerFirst(value);
                min=value;
            }else{
                dq.offerLast(value);
            }
        }
        
        st.add(value);
        top++;
    }
    
    public void pop() {
        int ans=st.get(top);
        if(ans==min){
            dq.pollFirst();
            min=dq.peekFirst();
        }
        st.remove(top);
        top--;
    }
    
    public int top() {
        return st.get(top);
    }
    
    public int getMin() {
        return min;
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