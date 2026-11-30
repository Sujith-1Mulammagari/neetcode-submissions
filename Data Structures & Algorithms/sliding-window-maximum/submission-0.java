class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> suj=new ArrayDeque<>();
        for(int i=0;i<k;i++)
        {
            while(!suj.isEmpty() && nums[suj.peekLast()]<nums[i])
            {
                // if(nums[suj.peekLast()]<nums[k])
                // {
                //     suj.pollLast();
                // }
                suj.pollLast();
            }
            suj.offerLast(i);
        }
        int[] result=new int[nums.length-k+1];
        int i=0,j=k;
        result[i]=nums[suj.peekFirst()];
        while(j<nums.length)
        {
            if(i==suj.peekFirst())
            {
                suj.pollFirst();
            }
            i++;
            while(!suj.isEmpty() && nums[j]>=nums[suj.peekLast()])
            {
                suj.pollLast();
            }
            // j++;
            suj.offerLast(j);
            j++;
            result[i]=nums[suj.peekFirst()];
        }
        return result;
    }
}
