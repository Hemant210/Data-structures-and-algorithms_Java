class LRUCache {
    class Node{
        int key, val;
        Node prev, next;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    int capacity;
    HashMap<Integer, Node> map;
    Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }
    
    public void addNode(Node node){
        Node temp = head.next;
        node.next = temp;
        node.prev = head;
        head.next = node;
        temp.prev = node;
    } 
    
    public void deleteNode(Node node){
        Node prevnode = node.prev;
        Node nextnode = node.next;
        prevnode.next = nextnode;
        nextnode.prev = prevnode;
    } 
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }

        Node ansnode = map.get(key);

        deleteNode(ansnode);
        addNode(ansnode);

        return ansnode.val;
    }
    
    public void put(int key, int value) {
        if(capacity <= 0) return;

        if(map.containsKey(key)){
            Node oldnode = map.get(key);
            oldnode.val = value;
            deleteNode(oldnode);
            addNode(oldnode);
            return;
        }

        if(map.size() == capacity){
            Node lru = tail.prev;
            map.remove(lru.key);
            deleteNode(lru);
        }

        Node newNode = new Node(key, value);
        addNode(newNode);
        map.put(key, newNode);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */