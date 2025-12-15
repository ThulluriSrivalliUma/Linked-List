public class Main {
    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.insert(56);
        list.insert(70);
        list.insertBetween(30,56,70);
        list.deleteFirst();
        list.display();
    }
}
