class SortedLinkedList<T extends Comparable<T>> {
    Nodes<T> head;
    void add(T data) {
        Nodes<T> newNode=new Nodes<>(data);
        if (head==null || data.compareTo(head.data)<0) {
            newNode.next=head;
            head=newNode;
            return;
        }
        Nodes<T> temp=head;
        while (temp.next!=null && temp.next.data.compareTo(data)<0) {
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }
    void display() {
        Nodes<T> temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
    int size() {
        int count=0;
        Nodes<T> temp=head;
        while (temp!=null) {
            count++;
            temp=temp.next;
        }
        return count;
    }
}
