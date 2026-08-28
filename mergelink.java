package day8;

public class mergelink {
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
        first.next = new Node(20);
        first.next.next = new Node(30);
        Node second = new Node(40);
        second.next = new Node(50);
        second.next.next = new Node(60);
        Node current = first;

        while (current.next != null) {
            current = current.next;
        }
        current.next = second;
        current = first;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
}