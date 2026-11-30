package Exercise1;

public class Queue {
    Node front;
    Node rear;
    public Queue() {
        front = null;
        rear = null;
    }
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (front == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    public int dequeue() {
        if (front == null) {
            return -1;
        }
        int value = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return value;
    }
    public boolean isEmpty() {
        return front == null;
    }
    public void display() {
        Node current = front;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}