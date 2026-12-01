// import java.util.Stack;
class Solution {
    public boolean isValid(String s) {
        Stack<Character> suj=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='[' || c=='{' || c=='(')
            {
                suj.add(c);
            }
            else if(!suj.isEmpty() && suj.peek()=='[' && c==']')
            {
                suj.pop();
            }
            else if(!suj.isEmpty() && suj.peek()=='{' && c=='}')
            {
                suj.pop();
            }
            else if(!suj.isEmpty() && suj.peek()=='(' && c==')')
            {
                suj.pop();
            }
            else{
                return false;
            }
        }
        return suj.isEmpty();
    }
}