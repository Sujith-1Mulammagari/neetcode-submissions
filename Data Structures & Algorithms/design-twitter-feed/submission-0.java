class data {
    int order;
    int val;
    public data(int order,int val) {
        this.order=order;
        this.val=val;
    }
}
class Twitter {

    int count=0;

    HashMap<Integer,HashSet<Integer>> followmap;
    HashMap<Integer,PriorityQueue<data>> tweetmap;

    public Twitter() {
        this.followmap=new HashMap<>();
        this.tweetmap=new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {


        count++;
        if(!tweetmap.containsKey(userId)){
            tweetmap.put(userId,new PriorityQueue<>((a,b) -> b.order - a.order));
        }
        tweetmap.get(userId).offer(new data(count,tweetId));
        // followmap.computeIfAbsent(userId,k -> new HashSet<>()).add(tweetId);
        // // map.get(userId).add(tweetId);
        // // if(!followmap.containsKey(userId)) {
        // //     followmap.put(userId,new HashSet<>());
        // // }
        // // followmap.put(userId,followmap.get(userId).add(tweetId));
        // // followmap.put(userId,followmap.getOrDefault(userId,new HashSet<>()))
    }
    
    public List<Integer> getNewsFeed(int userId) {
        // return map.get(userId);
        List<Integer> result=new ArrayList<>();

        PriorityQueue<PriorityQueue<data>> pq=new PriorityQueue<>((a,b) -> Integer.compare(b.peek().order,a.peek().order));

        // followmap.get(userId)
        if(!followmap.containsKey(userId)) {
            // return result;
            followmap.put(userId,new HashSet<>());
            followmap.get(userId).add(userId);
        }

        HashSet<Integer> set=followmap.get(userId);
        set.add(userId);
        // if(set.isEmpty()) return result;
        for(int i:set) {
            if(!tweetmap.containsKey(i)){
                continue;
            }
            PriorityQueue<data> temp =
        new PriorityQueue<>((a,b) -> Integer.compare(b.order,a.order));

    temp.addAll(tweetmap.get(i));

    pq.offer(temp);
            // pq.offer(tweetmap.get(i));
        }

        for(int i=0;i<10;i++) {
            if(pq.isEmpty()) {
                return result;
            }
            PriorityQueue<data> k1=pq.poll();
            data k=k1.poll();
            result.add(k.val);
            if(!k1.isEmpty()) {
                pq.add(k1);
            }
        }

        return result;

    }
    
    public void follow(int followerId, int followeeId) {
        // map1.get()
        followmap.computeIfAbsent(followerId,k -> new HashSet<>()).add(followeeId);
        // map.get(userId).add(tweetId);
        // if(!followmap.containsKey(userId)) {
        //     followmap.put(userId,new HashSet<>());
        // }
        // followmap.put(userId,followmap.get(userId).add(tweetId));
        // followmap.put(userId,followmap.getOrDefault(userId,new HashSet<>()))
    }
    
    public void unfollow(int followerId, int followeeId) {
        // if(!followmap.containsKey())
        if(followmap.get(followerId)==null) {
            return ;
        }
        followmap.get(followerId).remove(followeeId);
    }
}
