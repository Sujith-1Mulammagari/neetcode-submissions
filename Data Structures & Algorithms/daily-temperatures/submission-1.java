class Solution {
    public int[] dailyTemperatures(int[] temp) {
        int[] result=new int[temp.length];
        Deque<Integer> stack = new ArrayDeque<>();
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
        // while(!stack.isEmpty())
        // {
        //     result[stack.pop()]=0;
        // }
        return result;
    }
}
