package Exercise2;

public class StudentQueue {
    class Node {
        Student data;
        Node next;
        Node(Student data) {
            this.data = data;
            next = null;
        }
    }
    Node front;
    Node rear;
    public boolean isEmpty() {
        return front == null;
    }
    public void enqueue(Student s) {
        Node newNode = new Node(s);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }
        Student s = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return s;
    }
    public void display() {
        Node current = front;
        System.out.println("\nWaiting Queue:");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}