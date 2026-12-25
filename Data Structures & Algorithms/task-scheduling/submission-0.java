class var1 {
    char ch;
    int freq;
    int time;
    var1(char ch,int freq,int time) {
        this.ch=ch;
        this.time=time;
        this.freq=freq;
    }
}
class Solution {
    public int leastInterval(char[] tasks, int n) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:tasks) {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int cycle=0;
        Deque<var1> d=new ArrayDeque<>();
        PriorityQueue<Character> pq=new PriorityQueue<>((a,b) -> map.get(b)-map.get(a));
        // for(char c:tasks) {
        //     // map.put(c,map.getOrDefault(c,0)+1);
        // }
        for(char c:map.keySet()) {
            pq.offer(c);
        }
        while(!pq.isEmpty() || !d.isEmpty()) {
            if(!d.isEmpty()){
                var1 k=d.peek();
                if(k.time==cycle) {
                    pq.offer(k.ch);
                    d.poll();
                }
            }
            cycle++;
            if(!pq.isEmpty()) {
                char c=pq.poll();
                if(map.get(c)==1) {
                    map.remove(c);
                }
                else {
                    map.put(c,map.get(c)-1);
                    d.offer(new var1(c,map.get(c),cycle+n));
                }
            }
        }
        return cycle;
    }
}
