class Solution {
    public int largestRectangleArea(int[] heights) {
        // 7 
        // 7 1
        int result=0;
        Stack<Integer> stack=new Stack<>();
        // stack.add(-1);
        for(int i=0;i<=heights.length;i++)
        {
            int val;
            if(i==heights.length)
            {
                val=0;
            }
            else{
                val=heights[i];
                if(stack.isEmpty())
                {
                    stack.add(i);
                    continue;
                }
            }
            while(!stack.isEmpty() && val<heights[stack.peek()])
            {
                // if(stack.isEmpty())
                // {
                //     stack.add(i);
                //     continue;
                // }
                int height=heights[stack.pop()];
                int width;
                if(stack.isEmpty())
                {
                    width=i;
                }else{
                    width=i-stack.peek()-1;
                }
                result=Math.max(result,height*width);
                // stack.push(i);
            }
            stack.push(i);
        }
        // while(!stack.isEmpty())
        // {
        // int val=0,i=heights.length;
        // while(!stack.isEmpty() && val<=heights[stack.peek()])
        // {
        //     int height=heights[stack.pop()];
        //     int width;
        //     if(stack.isEmpty())
        //     {
        //         width=i;
        //     }
        //     else{
        //         width=i-stack.peek()-1;
        //     }
        //     result=Math.max(result,width*height);
        // }
        // // }
        return result;
    }
}
