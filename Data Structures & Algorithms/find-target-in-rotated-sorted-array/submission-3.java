class Solution {
    public int search(int[] nums, int target) {
        int i=0,j=nums.length-1;
        while(i<=j)
        {
            int mid=(i+j)/2;
            if(nums[mid]==target)
            {
                return mid;
            }
            else if(nums[mid]<target)
            {
                if(nums[j]==target)
                {
                    return j;
                }
                else if(nums[j]<target)
                {
                    // i=mid+1;
                    if(nums[i]>=nums[mid])
                    {
                        j=mid-1;
                    }
                    else{
                        i=mid+1;
                    }
                }
                else{
                    i=mid+1;
                }
            }
            else{
                if(nums[i]==target)
                {
                    return i;
                    // 27 30 5 6 7
                }
                else if(nums[i]>target ){
                    // i=mid+1;
                    if(nums[i] <= nums[mid])
                    {
                        i=mid+1;
                    }
                    else{
                        j=mid-1;
                    }
                }
                else{
                    j=mid-1;
                }
            }
        }
        return -1;
    }
}
