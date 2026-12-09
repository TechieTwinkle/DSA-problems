// Last updated: 09/12/2026, 17:25:50
class Solution {
    public int evalRPN(String[] tk) {
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<tk.length; i++){
            if(!tk[i].equals("+") && !tk[i].equals("-") 
            && !tk[i].equals("*")&& !tk[i].equals("/"))
             {
                st.push(Integer.parseInt(tk[i]));
             }
            else{
                if(!st.isEmpty()){
                    int v2 = st.pop();
                    int v1 = st.pop();

                    if(tk[i].equals("+")) st.push(v1+v2);
                    if(tk[i].equals("-")) st.push(v1-v2);
                    if(tk[i].equals("*")) st.push(v1*v2);
                    if(tk[i].equals("/")) st.push(v1/v2);
                }
            }
        }
        return st.pop();
    }
}