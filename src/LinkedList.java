class LinkedList {
    Node head;
    void insert(int data) {
        Node newNode= new Node(data);
        if (head==null) {
            head= newNode;
            return;
        }
        Node temp=head;
        while (temp.next!=null) {
            temp=temp.next;
        }
        temp.next=newNode;
    }
    boolean search(int key) {
        Node temp=head;
        while (temp!=null) {
            if (temp.data==key) {
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    void insertBetween(int data, int left, int right){
        Node newNode=new Node(data);
        Node temp=head;
        while (temp!=null && temp.next!=null) {
            if(temp.data==left && temp.next.data==right) {
                newNode.next = temp.next;
                temp.next = newNode;
                return;
            }
            temp=temp.next;
        }
    }
    int size() {
        int count=0;
        Node temp=head;
        while (temp!=null) {
            count++;
            temp=temp.next;
        }
        return count;
    }
    void insertAfter(int key, int newData) {
        Node node=head;
        while (node!=null) {
            if (node.data==key) {
                Node newNode=new Node(newData);
                newNode.next=node.next;
                node.next=newNode;
                return;
            }
            node=node.next;
        }
        System.out.println("Node with value "+key+" not found.");
    }
    void deleteLast(){
        Node temp=head;
        if (head==null) {
            System.out.println("List is empty");
            return;
        }
        if (head.next==null) { // only one node is present in the list
            head=null;
            return;
        }
        while (temp.next.next!=null) {
            temp=temp.next;
        }
        temp.next=null;
    }
    void delete(int key) {
        if (head==null) {
            return;
        }
        if (head.data==key) {
            head=head.next;
            return;
        }
        Node temp=head;
        while(temp.next!=null && temp.next.data!=key) {
            temp=temp.next;
        }
        if (temp.next==null){
            return;
        }
        temp.next=temp.next.next;
    }
    void display() {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
}
