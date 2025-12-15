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
    void deleteFirst() {
        if (head==null) {
            System.out.println("List is empty!!!");
            return;
        }
        head = head.next; // moving head to next node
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
