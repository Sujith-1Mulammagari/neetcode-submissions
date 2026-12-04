class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=0;
        for(int i:piles){
            max=Math.max(max,i);
        }
        int i=1,j=max,result=max;
        while(i<=j)
        {
            int mid=(i+j)/2;
            long sum=0;
            for(int k:piles)
            {
                sum+=(k/mid);
                if(k%mid!=0)
                {
                    sum++;
                }
            }
            if(sum<=h)
            {
                result=Math.min(result,mid);
                j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return result;
    }
}
