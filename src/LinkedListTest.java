import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test
    void display() {
        LinkedList ll=new LinkedList();
        ll.insert(70);
        ll.insert(60);
        ll.insert(25);
        assertTrue(ll.search(60));
        assertFalse(ll.search(20));
    }
}