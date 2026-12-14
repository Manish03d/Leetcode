class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk=new Stack<>();
        for(String ch:tokens){
            if(ch.equals("+")||ch.equals("-")||ch.equals("*")||ch.equals("/")){
                int op2=stk.pop();
                int op1=stk.pop();
                if(ch.equals("+"))stk.push(op1+op2);
                else if(ch.equals("-"))stk.push(op1-op2);
                else if(ch.equals("*"))stk.push(op1*op2);
                else if(ch.equals("/"))stk.push(op1/op2);
            }
            else
            stk.push(Integer.parseInt(ch));
        }
        return stk.peek();
    }
}