class Solution {
    public int findMin(int[] nums) {
        int min=Integer.MAX_VALUE,i=0,j=nums.length-1;
        while(i<=j)
        {
            int mid=(i+j)/2;
            int val=nums[mid];
            min=Math.min(val,min);
            if(val>nums[j])
            {
                i=mid+1;
            }
            else{
                j=mid-1;
            }
        }
        return min;

        // 4 5 6 7 8 0 1 2 3
        // 0 1 2 3 4 5 6 7 8
        // 0 1 2 3
        // 5 6 7 8
        // 0
        // 5
        // 5 4 1 2 3
    }
}
