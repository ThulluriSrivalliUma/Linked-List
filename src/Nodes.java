class Nodes<T extends Comparable<T>> {
    T data;
    Nodes<T> next;
    Nodes(T data) {
        this.data=data;
        this.next=null;
    }
}
