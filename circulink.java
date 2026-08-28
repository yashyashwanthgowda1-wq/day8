package day8;

public class circulink {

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

        // Connect the nodes
        first.next = second;
        second.next = third;
        third.next = first; // Circular connection

        Node current = first;

        for (int i = 0; i < 3; i++) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("(back to first node)");
    }
}