/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null) return null;
        HashMap<Node,Node> map=new HashMap<>();
        // map.put(node,new Node(node.val));
        Deque<Node> q=new ArrayDeque<>();
        Node temp=new Node(node.val);
        q.add(node);
        map.put(node,temp);
        while(!q.isEmpty()) {
            Node copy=q.poll();
            for(Node i:copy.neighbors) {
                if(!map.containsKey(i)) {
                    Node n=new Node(i.val);
                    map.put(i,n);
                    q.add(i);
                }
                map.get(copy).neighbors.add(map.get(i));
            }
        }
        return map.get(node);
    }
}