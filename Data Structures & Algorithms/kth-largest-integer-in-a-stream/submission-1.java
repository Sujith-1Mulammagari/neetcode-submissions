class KthLargest {

    int k;
    PriorityQueue<Integer> pq=new PriorityQueue<>();
    // PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
    public KthLargest(int k, int[] nums) {
        this.k=k;
        for(int i:nums) {
            pq.offer(i);
        }
        // while(pq.size()!=k) {
        //     pq.poll();
        // }
    }
    
    public int add(int val) {
        pq.offer(val);
        while(pq.size()!=k) {
            pq.poll();
        }
        // pq.poll();
        return pq.peek();
    }
}
