import java.util.ArrayList;
import java.util.List;

// Simplified B+ Tree for demonstration purposes focusing on range queries.
// It acts as a sorted index linking leaves.
public class BPlusTree {
    class Node {
        Document data;
        Node next;
        
        Node(Document data) {
            this.data = data;
        }
    }

    // Using a simplistic sorted linked list representation to simulate the leaf level 
    // of a B+ Tree for range query demonstration, as full B+ Tree with splitting 
    // is excessive for standard console demo without external DBs.
    private Node head;

    public void insert(Document doc) {
        Node newNode = new Node(doc);
        if (head == null || head.data.getDocId() >= doc.getDocId()) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.data.getDocId() < doc.getDocId()) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public List<Document> rangeQuery(int startId, int endId) {
        List<Document> result = new ArrayList<>();
        Node current = head;
        // Find start
        while (current != null && current.data.getDocId() < startId) {
            current = current.next;
        }
        // Collect till end
        while (current != null && current.data.getDocId() <= endId) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    public void display() {
        Node current = head;
        System.out.println("B+ Tree (Leaf Level) Contents:");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}
