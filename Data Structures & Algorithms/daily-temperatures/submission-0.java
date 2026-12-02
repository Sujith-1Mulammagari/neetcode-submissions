class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int[] result=new int[temp.length];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<temp.length;i++)
        {
            // if(!stack.isEmpty())
            // {
                while(!stack.isEmpty() && temp[i]>temp[stack.peek()])
                {
                    result[stack.peek()]=i-stack.peek();
                    stack.pop();
                }
            // }
            stack.push(i);
        }
        while(!stack.isEmpty())
        {
            result[stack.pop()]=0;
        }
        return result;
    }
}
