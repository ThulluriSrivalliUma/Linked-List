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
    void insertAtBeginning(int data) {
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    void insertAtLast(int data) {
        Node newNode=new Node(data);
        if (head==null) { //if list is empty
            head=newNode;
            return;
        }
        Node temp=head;
        while (temp.next!=null) {
            temp=temp.next;
        }
        temp.next=newNode;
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
