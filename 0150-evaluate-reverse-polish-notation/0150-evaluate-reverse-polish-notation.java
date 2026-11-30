class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st =  new Stack<>();
        for(String i : tokens ){
            if(i.equals("+")){
                int a = st.pop();
                int b = st.pop();
                int c = a+b;
                st.push(c);
            }
            else if (i.equals("-")){
                int a = st.pop();
                int b = st.pop();
                int c = b-a;
                st.push(c);

            }
            else if (i.equals("*")){
                int a = st.pop();
                int b = st.pop();
                int c = a*b;
                st.push(c);

            }
            else if (i.equals("/")){
                int a = st.pop();
                int b = st.pop();
                int c = b/a;
                st.push(c);

            }
            else{
                st.push(Integer.valueOf(i));
            }
        }
        return st.pop();
        
    }
}