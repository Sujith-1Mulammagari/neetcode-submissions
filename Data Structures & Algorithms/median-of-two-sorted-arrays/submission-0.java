class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length)
        {
            int[] temp=nums1;
            nums1=nums2;
            nums2=temp;
        }
        int i=0,j=nums1.length;
        while(i<=j){
            int p1=i+(j-i)/2;
            int p2=(nums1.length+nums2.length+1)/2 - p1;
            
            int l1= (p1==0)?Integer.MIN_VALUE:nums1[p1-1];
            int r1= (p1==nums1.length)?Integer.MAX_VALUE:nums1[p1];
            int l2= (p2==0)?Integer.MIN_VALUE:nums2[p2-1];
            int r2= (p2==nums2.length)?Integer.MAX_VALUE:nums2[p2];

            if(l1<=r2 && l2<=r1)
            {
                if((nums1.length+nums2.length)%2==0)
                {
                    return (Math.max(l1,l2)+Math.min(r1,r2))/2.0;
                }
                else{
                    return Math.max(l1,l2);
                }
            }
            else if(l1>r2){
                j=p1-1;
            }
            else{
                i=p1+1;
            }
        }
        return 0.0;
    }
}