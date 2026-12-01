class Solution {
    public static void oper(Stack<Integer> suj,String s)
    {
        if(s.equals("/"))
        {
            int a=suj.peek();
            suj.pop();
            int b=suj.peek();
            suj.pop();
            suj.push(b/a);
        }
        else if(s.equals("*"))
        {
            int a=suj.peek();
            suj.pop();
            int b=suj.peek();
            suj.pop();
            suj.push(b*a);
        }
        else if(s.equals("-"))
        {
            int a=suj.peek();
            suj.pop();
            int b=suj.peek();
            suj.pop();
            suj.push(b-a);
        }
        else
        {
            int a=suj.peek();
            suj.pop();
            int b=suj.peek();
            suj.pop();
            suj.push(b+a);
        }
    }
    public int evalRPN(String[] tokens) {
        Stack<Integer> suj=new Stack<>();
        for(String s:tokens)
        {
            if(s.equals("/") || s.equals("+") || s.equals("-") || s.equals("*"))
            {
                oper(suj,s);
            }
            else{
                suj.push(Integer.parseInt(s));
            }
        }
        return suj.peek();
    }
    // return suj.peek();
}
