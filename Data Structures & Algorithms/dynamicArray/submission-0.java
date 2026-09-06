class DynamicArray {
    int size=0;
    Map<Integer, ListNode> hm;
    ListNode head;
    ListNode tail;
    public DynamicArray(int capacity) {
        this.size=capacity;
        this.hm=new HashMap<>();
        this.head=new ListNode(-1,-1);
        this.tail=new ListNode(-1,-1);
        head.next=tail;
        tail.prev=head;
    }

    public int get(int i) {
        ListNode cur=hm.get(i);
        return cur.val;
    }

    public void set(int i, int n) {
        ListNode cur=hm.get(i);
        cur.val=n;
    }

    public void pushback(int n) {
        if(hm.size()>=size) {
            resize();
        }
        int index=hm.size();
        ListNode create=new ListNode(index, n);
        hm.put(index, create);
        tail.prev.next=create;
        create.prev=tail.prev;
        tail.prev=create;
        create.next=tail;
    }

    public int popback() {
        ListNode last=tail.prev;
        last.prev.next=tail;
        tail.prev=last.prev;
        last.prev=null;
        last.next=null;
        hm.remove(last.key);
        return last.val;
    }

    private void resize() {
        size*=2;
    }

    public int getSize() {
        return hm.size();
    }

    public int getCapacity() {
        return size;
    }
}
class ListNode {
    int key;
    int val;
    ListNode prev;
    ListNode next;
    public ListNode(int key, int val) {
        this.key=key;
        this.val=val;
        this.prev=null;
        this.next=null;
    }
}
