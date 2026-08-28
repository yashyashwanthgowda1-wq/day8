package day8;

public class reverselink {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        // Original list: 10 -> 20 -> 30 -> null
        first.next = second;
        second.next = third;

        Node previous = null;
        Node current = first;
        Node nextNode;

        // Reverse the links
        while (current != null) {
            nextNode = current.next; // Save the next node
            current.next = previous; // Reverse the link
            previous = current;      // Move previous forward
            current = nextNode;      // Move current forward
        }

        // previous is now the first node of the reversed list
        first = previous;

        // Print the reversed list
        current = first;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
}