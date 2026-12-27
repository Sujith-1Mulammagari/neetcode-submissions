class data {
    int order;
    int val;

    public data(int order, int val) {
        this.order = order;
        this.val = val;
    }
}

class Twitter {

    int count = 0;

    HashMap<Integer, HashSet<Integer>> followmap;
    HashMap<Integer, PriorityQueue<data>> tweetmap;

    public Twitter() {
        this.followmap = new HashMap<>();
        this.tweetmap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {

        count++;

        if (!tweetmap.containsKey(userId)) {
            tweetmap.put(userId,
                new PriorityQueue<>((a, b) -> Integer.compare(b.order, a.order)));
        }

        tweetmap.get(userId).offer(new data(count, tweetId));
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Integer> result = new ArrayList<>();

        PriorityQueue<PriorityQueue<data>> pq =
            new PriorityQueue<>((a, b) ->
                Integer.compare(b.peek().order, a.peek().order));

        if (!followmap.containsKey(userId)) {
            followmap.put(userId, new HashSet<>());
            followmap.get(userId).add(userId);
        }

        HashSet<Integer> set = followmap.get(userId);
        set.add(userId);

        for (int i : set) {

            if (!tweetmap.containsKey(i)) {
                continue;
            }

            PriorityQueue<data> original = tweetmap.get(i);

            PriorityQueue<data> temp =
                new PriorityQueue<>((a, b) ->
                    Integer.compare(b.order, a.order));

            PriorityQueue<data> copy = new PriorityQueue<>(original);

            for (int j = 0; j < 10 && !copy.isEmpty(); j++) {
                temp.offer(copy.poll());
            }

            pq.offer(temp);
        }

        for (int i = 0; i < 10; i++) {

            if (pq.isEmpty()) {
                return result;
            }

            PriorityQueue<data> k1 = pq.poll();

            data k = k1.poll();

            result.add(k.val);

            if (!k1.isEmpty()) {
                pq.add(k1);
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {
        followmap.computeIfAbsent(followerId, k -> new HashSet<>())
                 .add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        if (followmap.get(followerId) == null) {
            return;
        }

        followmap.get(followerId).remove(followeeId);
    }
}