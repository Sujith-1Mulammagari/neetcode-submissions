class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        // 4 6 7 8 10 10
        // 6 3 1 8
        // 8 5 2 9
        // 10 7 3 10
        // 3 4 10 3
        // 3 3
        // 7 4 3 0
        // 1 2 2 1
        // 3 3 4 10
        int[][] cars=new int[position.length][2];
        for(int i=0;i<speed.length;i++)
        {
            cars[i][0]=position[i];
            cars[i][1]=speed[i];
        }
        Arrays.sort(cars,(a,b)->b[0]-a[0]);
        Stack<Double> stack=new Stack<>();
        for(int i=0;i<speed.length;i++)
        {
            double val=(double)(target-cars[i][0])/cars[i][1];
            if(!stack.isEmpty() && val<=stack.peek())
            {
                // stack.pop();
                continue;
            }
            else{
                stack.push(val);
            }
        }
        return stack.size();
    }
}
