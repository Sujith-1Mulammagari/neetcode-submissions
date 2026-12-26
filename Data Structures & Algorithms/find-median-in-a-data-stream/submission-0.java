class MedianFinder {
    PriorityQueue<Integer> max;
    PriorityQueue<Integer> min;
    public MedianFinder() {
        max=new PriorityQueue<>();
        min=new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        // 1 2 3
        // 6 5 4
        // 3 2 1
        // 4 5 6
        // 1
        // 6
        if(min.isEmpty()) {
            min.offer(num);
        }
        else if(num>min.peek()) {
            max.offer(num);
            if(max.size()-min.size()==2) {
                int k=max.poll();
                min.offer(k);
            }
        }
        else {
            min.offer(num);
            if(min.size()-max.size()==2) {
                int k=min.poll();
                max.offer(k);
            }
        }
    }
    
    public double findMedian() {
        if(min.size()==max.size()) {
            // return (double)((min.peek()+max.peek()) / 2);
            return (min.peek()+max.peek()) / 2.0;
        }
        else if(min.size()>max.size()) {
            return (double)(min.peek());
        }
        return (double)max.peek();
    }
}
