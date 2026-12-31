class Solution {

    public void gen(int close,int open,StringBuilder sb,int n) {
        if(close+open==2*n) {
            result.add(sb.toString());
            return;
        }
        if(open<n) {
            sb.append('(');
            gen(close,open+1,sb,n);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open) {
            sb.append(')');
            gen(close+1,open,sb,n);
            sb.deleteCharAt(sb.length()-1);
        }
        // if(open==n) {
        //     sb.append(')');
        //     close++;
        //     gen(close,open,sb,n);
        //     close--;
        //     sb.deleteCharAt(sb.length()-1);
        //     return;
        // }
        // if(close==open) {
        //     sb.append('(');
        //     open++;
        //     gen(close,open,sb,n);
        //     open--;
        //     sb.deleteCharAt(sb.length()-1);
        //     return;
        // }
        // // if(open==n) {
        // //     sb.append(')');
        // //     close++;
        // //     gen(close,open,sb,n);
        // //     close--;
        // //     sb.deleteCharAt(sb.length()-1);
        // //     return;
        // // }
        // if(open>close) {
        //     // if(open!=n) {
        //     sb.append('(');
        //     open++;
        //     gen(close,open,sb,n);
        //     sb.deleteCharAt(sb.length()-1);
        //     open--;
        //     sb.append(')');
        //     close++;
        //     gen(close,open,sb,n);
        //     close--;
        //     sb.deleteCharAt(sb.length()-1);
        //     return;
        //     // }
        // }
    }

    List<String> result=new ArrayList<>();
    public List<String> generateParenthesis(int n) {
        int close=0,open=0;
        StringBuilder sb=new StringBuilder();
        gen(close,open,sb,n);
        return result;
    }
}
