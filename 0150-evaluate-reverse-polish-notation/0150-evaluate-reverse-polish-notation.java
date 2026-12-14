class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String curr=tokens[i];
            if(curr.equals("+")||curr.equals("-")||curr.equals("*")||curr.equals("/")){
                String a=st.pop();
                String b=st.pop();
                int aa=Integer.parseInt(a);
                int bb=Integer.parseInt(b);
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
                String ans=String.valueOf(res);
                st.push(ans);
            }else{
                st.push(curr);
            }
        }
        return Integer.parseInt(st.peek());
    }
}