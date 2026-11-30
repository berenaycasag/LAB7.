package Exercise2;

public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();
        // Create students
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);
        // Add students to list
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);
        // Add students to queue
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);
        // Display queue
        waitingQueue.display();
        // Grade students
        System.out.println("\n--- Grading Assignments ---");
        Student s;
        s = waitingQueue.dequeue();
        studentList.updateGrade(s.studentId, 80);
        System.out.println(s.name + " graded: 80");
        s = waitingQueue.dequeue();
        studentList.updateGrade(s.studentId, 95);
        System.out.println(s.name + " graded: 95");
        s = waitingQueue.dequeue();
        studentList.updateGrade(s.studentId, 65);
        System.out.println(s.name + " graded: 65");
        // Display remaining queue
        waitingQueue.display();
        // Search student
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        }
        // Delete student
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        }
        // Display records
        studentList.displayForward();
        // Selection Sort
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
    }
}