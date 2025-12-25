public class SortedLinkedListMain {
    public static void main(String[] args) {
        SortedLinkedList<Integer> list=new SortedLinkedList<>();
        list.add(56);
        list.add(30);
        list.add(40);
        list.add(70);
        System.out.println("Sorted Linked List:");
        list.display();
        System.out.println("Size of list: "+list.size());
    }
}
