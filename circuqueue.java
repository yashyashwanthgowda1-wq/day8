package day8;
public class circuqueue {

    static int[] queue = new int[5];
    static int front = 0;
    static int rear = -1;
    static int size = 0;
    static void enqueue(int value) {
        if (size == queue.length) {
            System.out.println("Queue is full");
        } else {
            rear = (rear + 1) % queue.length;
            queue[rear] = value;
            size++;
            System.out.println(value + " added");
        }
    }
    static void dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
        } else {
            System.out.println(queue[front] + " removed");
            front = (front + 1) % queue.length;
            size--;
        }
    }
    static void display() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Queue available elements:");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % queue.length;
            System.out.print(queue[index] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        enqueue(10);
        enqueue(20);
        enqueue(30);
        enqueue(40);
        enqueue(50);
        display();
        dequeue();
        dequeue();
        display();
        enqueue(60);
        enqueue(70);
        display();
    }
}