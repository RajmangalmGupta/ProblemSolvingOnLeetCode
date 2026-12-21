class Solution {
    public int evalRPN(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(String op : operations){
            if(op.equals("+")){
                int x = st.pop();
                int y = st.pop();
                st.push(x + y);
            }
            else if(op.equals("-")){
                int x = st.pop();
                int y = st.pop();
                st.push(y-x);
            }
            else if(op.equals("*")){
                int x = st.pop();
                int y = st.pop();
                st.push(x * y);
            }
            else if(op.equals("/")){    
                int x = st.pop();
                int y = st.pop();
                st.push(y/x);
            }
            else{
                st.push(Integer.parseInt(op));
            }
        }
        return st.pop();
    }
}