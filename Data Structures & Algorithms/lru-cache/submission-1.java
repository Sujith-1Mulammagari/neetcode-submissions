class Node {
    int val;
    int key;
    Node next;
    Node prev;
    public Node(int key,int val){
        // this.val=val;
        this.key=key;
        this.val=val;
        this.next=null;
        this.prev=null;
    }
}
class LRUCache {
    int capacity;
    HashMap<Integer,Node> map;
    Node dummy_head;
    Node dummy_tail;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        map=new HashMap<>();
        dummy_head = new Node(-1, -1);
        dummy_tail = new Node(-1, -1);
        dummy_head.next=dummy_tail;
        dummy_tail.prev=dummy_head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node temp=map.get(key);
            // return temp.val;
            // i dont know how to move this node to MRU
            // i will try
            // Node p=temp.prev;
            // Node t=temp.next;
            temp.prev.next=temp.next;
            temp.next.prev=temp.prev;
            // temp.next=null;
            temp.next=dummy_tail;
            dummy_tail.prev.next=temp;
            temp.prev=dummy_tail.prev;
            dummy_tail.prev=temp;
            // dummy_tail.next=temp;
            // dummy_tail=dummy_tail.next;
            return temp.val;
        }
        else{
            return -1;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node temp=map.get(key);
            temp.val=value;
            // i dont know how to move this node to MRU
            // i will try
            // Node p=temp.prev;
            // Node t=temp.next;
            temp.prev.next=temp.next;
            temp.next.prev=temp.prev;


            dummy_tail.prev.next=temp;
            temp.prev=dummy_tail.prev;
            temp.next=dummy_tail;
            dummy_tail.prev=temp;



            // temp.next=null;
            // temp.prev=dummy_tail;
            // dummy_tail.next=temp;
            // dummy_tail=dummy_tail.next;
        }
        else{
            if(map.size()==capacity){
                map.remove(dummy_head.next.key);
                dummy_head.next=dummy_head.next.next;
                dummy_head.next.prev=dummy_head;
                // dummy.prev=null;
            }
            Node new1=new Node(key,value);
            map.put(key,new1);
            dummy_tail.prev.next=new1;
            new1.prev=dummy_tail.prev;
            dummy_tail.prev=new1;
            new1.next=dummy_tail;
        }
    }
}
