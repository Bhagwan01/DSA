class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String curr=tokens[i];
            if(curr.equals("+")||curr.equals("-")||curr.equals("*")||curr.equals("/")){
                int aa=st.pop();
                int bb=st.pop();
                int res=1;
                if(curr.equals("+")){
                    res=bb+aa;
                }else if(curr.equals("-")){
                    res=bb-aa;
                }else if(curr.equals("*")){
                    res=bb*aa;
                }else{
                    res=bb/aa;
                }
                
                st.push(res);
            }else{
                st.push(Integer.parseInt(curr));
            }
        }
        return st.peek();
    }
}