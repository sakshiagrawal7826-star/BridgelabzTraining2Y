
class Node {
    int processId;
    int burstTime;
    int remainingTime;
    int priority;
    Node next;

    Node(int id, int bt, int p) {
        processId = id;
        burstTime = bt;
        remainingTime = bt;
        priority = p;
        next = null;
    }
}

public class RoundRobinScheduling {

    Node head = null;
    int count = 0;

    // 1. Add process at end
    void addProcess(int id, int bt, int priority) {
        Node newNode = new Node(id, bt, priority);

        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Node temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.next = head;
        }

        count++;
        System.out.println("Process added successfully.");
    }

    // 2. Remove process by ID
    void removeProcess(int id) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;
        Node previous = null;

        do {
            if (current.processId == id) {

                if (current.next == current) {
                    head = null;
                } else {
                    if (current == head) {
                        Node last = head;

                        while (last.next != head) {
                            last = last.next;
                        }

                        head = head.next;
                        last.next = head;
                    } else {
                        previous.next = current.next;
                    }
                }

                count--;
                System.out.println("Process removed.");
                return;
            }

            previous = current;
            current = current.next;

        } while (current != head);

        System.out.println("Process not found.");
    }

    // 3. Display circular list
    void display() {
        if (head == null) {
            System.out.println("No processes remaining.");
            return;
        }

        Node temp = head;

        do {
            System.out.print(
                "P" + temp.processId +
                "(Remaining: " + temp.remainingTime + ") -> "
            );

            temp = temp.next;

        } while (temp != head);

        System.out.println("(Back to Head)");
    }

    // 4. Round Robin Scheduling
    void roundRobin(int quantum) {

        if (quantum <= 0) {
            System.out.println("Time quantum must be positive.");
            return;
        }

        if (head == null) {
            System.out.println("No processes available.");
            return;
        }

        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;
        int currentTime = 0;
        int totalProcesses = count;

        Node current = head;

        System.out.println("\n--- Round Robin Scheduling ---");

        while (head != null) {

            System.out.println("\nExecuting Process P" +
                               current.processId);

            if (current.remainingTime > quantum) {
                current.remainingTime -= quantum;
                currentTime += quantum;
            } else {
                currentTime += current.remainingTime;

                int turnaroundTime = currentTime;
                int waitingTime =
                    turnaroundTime - current.burstTime;

                totalTurnaroundTime += turnaroundTime;
                totalWaitingTime += waitingTime;

                current.remainingTime = 0;

                System.out.println("Process P" +
                                   current.processId +
                                   " completed.");

                System.out.println("Waiting Time: " +
                                   waitingTime);

                System.out.println("Turnaround Time: " +
                                   turnaroundTime);
            }

            // Move to next process or remove completed process
            if (current.remainingTime == 0) {

                Node nextProcess = current.next;
                int completedId = current.processId;

                removeProcess(completedId);

                if (head != null) {
                    current = nextProcess;
                }

            } else {
                current = current.next;
            }

            System.out.println("Process Queue:");
            display();
        }

        // 5. Average waiting and turnaround time
        System.out.println("\n--- Scheduling Results ---");

        System.out.println("Average Waiting Time = " +
            (double) totalWaitingTime / totalProcesses);

        System.out.println("Average Turnaround Time = " +
            (double) totalTurnaroundTime / totalProcesses);
    }

    public static void main(String[] args) {

        RoundRobinScheduling rr =
            new RoundRobinScheduling();

        // Adding processes
        rr.addProcess(1, 5, 2);
        rr.addProcess(2, 4, 1);
        rr.addProcess(3, 2, 3);
        rr.addProcess(4, 6, 2);

        System.out.println("\nInitial Process Queue:");
        rr.display();

        // Time Quantum
        int quantum = 2;

        System.out.println("\nTime Quantum: " + quantum);

        rr.roundRobin(quantum);
    }
}
