package Exercise2;

public class StudentDoublyList {
    class Node {
        Student data;
        Node next;
        Node prev;
        Node(Student data) {
            this.data = data;
            next = null;
            prev = null;
        }
    }
    Node head;
    Node tail;
    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    public boolean updateGrade(int studentId, int newGrade) {
        Student s = search(studentId);
        if (s != null) {
            s.grade = newGrade;
            return true;
        }
        return false;
    }
    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }
                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }
    public void displayForward() {
        Node current = head;
        System.out.println("\nStudent Records (Forward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
    public void selectionSort() {
        Node current = head;
        while (current != null) {
            Node min = current;
            Node temp = current.next;
            while (temp != null) {
                if (temp.data.grade < min.data.grade) {
                    min = temp;
                }
                temp = temp.next;
            }
            Student s = current.data;
            current.data = min.data;
            min.data = s;
            current = current.next;
        }
    }
    public void insertionSort() {
        Node current = head.next;
        while (current != null) {
            Node previous = current.prev;
            while (previous != null &&
                    previous.data.grade > current.data.grade) {
                Student s = previous.data;
                previous.data = current.data;
                current.data = s;
                previous = previous.prev;
            }
            current = current.next;
        }
    }
}