public class Main {
    public static void main(String[] args){
        LinkedList list = new LinkedList();
        list.insert(56);
        list.insert(70);
        list.insertBetween(30,56,70);
        boolean output=list.search(30);
        if(output){
            System.out.println("Element Found.");
        }
        else {
            System.out.println("Element not found.");
        }
        System.out.println("List before inserting the element at required position: ");
        list.display();
        list.insertAfter(30,40);
        System.out.println("List after inserting the element at required position: ");
        list.display();
        list.delete(40);
        list.display();
        System.out.println("Size of the Linked List: "+list.size());
    }
}
