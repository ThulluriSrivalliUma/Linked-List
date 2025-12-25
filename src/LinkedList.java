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

    void display() {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
}
