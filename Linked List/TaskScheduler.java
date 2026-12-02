
import java.util.Scanner;

class TaskNode {
    int id, priority;
    String name, dueDate;
    TaskNode next;

    TaskNode(int id, String name, int priority, String dueDate) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.dueDate = dueDate;
        next = null;
    }
}

public class TaskScheduler {

    static TaskNode head = null, tail = null, current = null;
    static Scanner sc = new Scanner(System.in);

    static TaskNode createTask() {
        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Task Name: ");
        String name = sc.next();

        System.out.print("Enter Priority: ");
        int priority = sc.nextInt();

        System.out.print("Enter Due Date: ");
        String date = sc.next();

        return new TaskNode(id, name, priority, date);
    }

    static void addFirst() {
        TaskNode newNode = createTask();

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            current = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }

        System.out.println("Task Added!");
    }

    static void addLast() {
        TaskNode newNode = createTask();

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            current = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        System.out.println("Task Added!");
    }

    static void addPosition() {
        System.out.print("Enter Position: ");
        int pos = sc.nextInt();

        if (pos < 1) {
            System.out.println("Invalid Position!");
            return;
        }

        if (pos == 1) {
            addFirst();
            return;
        }

        TaskNode temp = head;

        for (int i = 1; i < pos - 1 && temp.next != head; i++) {
            temp = temp.next;
        }

        if (temp == tail && pos > 1) {
            addLast();
            return;
        }

        if (temp.next == head) {
            System.out.println("Invalid Position!");
            return;
        }

        TaskNode newNode = createTask();
        newNode.next = temp.next;
        temp.next = newNode;

        System.out.println("Task Added!");
    }

    static void delete() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        System.out.print("Enter Task ID: ");
        int id = sc.nextInt();

        TaskNode temp = head;
        TaskNode prev = tail;

        do {
            if (temp.id == id) {
                if (head == tail) {
                    head = tail = current = null;
                } else {
                    prev.next = temp.next;

                    if (temp == head) {
                        head = temp.next;
                    }

                    if (temp == tail) {
                        tail = prev;
                    }

                    tail.next = head;

                    if (current == temp) {
                        current = temp.next;
                    }
                }

                temp.next = null;
                System.out.println("Task Deleted!");
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Task Not Found!");
    }

    static void viewCurrent() {
        if (current == null) {
            System.out.println("No Task Available!");
            return;
        }

        System.out.println("Current Task: " + current.name);
        System.out.println("Task ID: " + current.id);
        System.out.println("Priority: " + current.priority);
        System.out.println("Due Date: " + current.dueDate);

        current = current.next;
    }

    static void display() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        TaskNode temp = head;

        do {
            System.out.println("\nTask ID: " + temp.id);
            System.out.println("Name: " + temp.name);
            System.out.println("Priority: " + temp.priority);
            System.out.println("Due Date: " + temp.dueDate);

            temp = temp.next;
        } while (temp != head);
    }

    static void search() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        System.out.print("Enter Priority: ");
        int priority = sc.nextInt();

        TaskNode temp = head;
        boolean found = false;

        do {
            if (temp.priority == priority) {
                System.out.println("Task Found: " + temp.name);
                System.out.println("Task ID: " + temp.id);
                System.out.println("Due Date: " + temp.dueDate);
                found = true;
            }

            temp = temp.next;
        } while (temp != head);

        if (!found) {
            System.out.println("Task Not Found!");
        }
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- TASK SCHEDULER ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Delete Task");
            System.out.println("5. View Current Task and Next");
            System.out.println("6. Display All Tasks");
            System.out.println("7. Search by Priority");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addFirst(); break;
                case 2: addLast(); break;
                case 3: addPosition(); break;
                case 4: delete(); break;
                case 5: viewCurrent(); break;
                case 6: display(); break;
                case 7: search(); break;
                case 8: System.out.println("Exit"); break;
                default: System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }
}
