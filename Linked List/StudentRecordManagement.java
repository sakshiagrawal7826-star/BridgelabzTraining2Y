
import java.util.Scanner;

class Node {
    int roll, age;
    String name, grade;
    Node next;

    Node(int roll, String name, int age, String grade) {
        this.roll = roll;
        this.name = name;
        this.age = age;
        this.grade = grade;
        next = null;
    }
}

public class StudentRecordManagement {

    static Node head = null;
    static Node tail = null;
    static Scanner sc = new Scanner(System.in);

    static Node createNode() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Grade: ");
        String grade = sc.nextLine();

        return new Node(roll, name, age, grade);
    }
    static void addFirst() {
        Node newNode = createNode();

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }

        System.out.println("Student added successfully!");
    }
    static void addLast() {
        Node newNode = createNode();

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        System.out.println("Student added successfully!");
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

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position!");
            return;
        }

        Node newNode = createNode();

        newNode.next = temp.next;
        temp.next = newNode;

        if (newNode.next == null) {
            tail = newNode;
        }

        System.out.println("Student added successfully!");
    }

    static void delete() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        if (head.roll == roll) {
            Node temp = head;
            head = head.next;
            temp.next = null;

            if (head == null) {
                tail = null;
            }

            System.out.println("Student deleted!");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.roll != roll) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student Not Found!");
        } else {
            Node del = temp.next;
            temp.next = del.next;

            if (del == tail) {
                tail = temp;
            }

            del.next = null;
            System.out.println("Student deleted!");
        }
    }
    static void search() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        Node temp = head;

        while (temp != null) {
            if (temp.roll == roll) {
                System.out.println("Student Found!");
                System.out.println("Name: " + temp.name);
                System.out.println("Age: " + temp.age);
                System.out.println("Grade: " + temp.grade);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student Not Found!");
    }

    static void display() {
        if (head == null) {
            System.out.println("List is Empty!");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.println("\nRoll Number: " + temp.roll);
            System.out.println("Name: " + temp.name);
            System.out.println("Age: " + temp.age);
            System.out.println("Grade: " + temp.grade);

            temp = temp.next;
        }
    }
    static void updateGrade() {
        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Node temp = head;

        while (temp != null) {
            if (temp.roll == roll) {
                System.out.print("Enter New Grade: ");
                temp.grade = sc.nextLine();

                System.out.println("Grade Updated!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student Not Found!");
    }
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n--- STUDENT RECORD MANAGEMENT ---");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Delete by Roll Number");
            System.out.println("5. Search Student");
            System.out.println("6. Display Students");
            System.out.println("7. Update Grade");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addFirst(); break;
                case 2: addLast(); break;
                case 3: addPosition(); break;
                case 4: delete(); break;
                case 5: search(); break;
                case 6: display(); break;
                case 7: updateGrade(); break;
                case 8: System.out.println("Program Ended!"); break;
                default: System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
