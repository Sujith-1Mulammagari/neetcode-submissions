class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] ans=new int[k][2];
        // HashMap<Integer
        // PriorityQueue<int[]> pq=new PriorityQueue<>((a,b) -> Integer.compare((((a[0]*a[0])+(a[1]*a[1])),((b[0]*b[0])+(b[1]*b[1])))));
        PriorityQueue<int[]> pq=new PriorityQueue<>((b,a) -> Integer.compare(a[0]*a[0] + a[1]*a[1] , b[0]*b[0] + b[1]*b[1]));
        for(int i=0;i<points.length;i++) {
            pq.offer(points[i]);
            if(pq.size()>k){
                pq.poll();
            }
        }
        for(int i=0;i<k;i++) {
            ans[i]=pq.poll();
        }
        return ans;
    }
}
