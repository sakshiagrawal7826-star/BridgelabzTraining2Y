
import java.util.Scanner;

class MovieNode {
    String title, director;
    int year;
    double rating;
    MovieNode next, prev;

    MovieNode(String title, String director, int year, double rating) {
        this.title = title;
        this.director = director;
        this.year = year;
        this.rating = rating;
        next = prev = null;
    }
}

public class MovieManagementSystem {

    static MovieNode head = null, tail = null;
    static Scanner sc = new Scanner(System.in);

    static MovieNode createMovie() {
        System.out.print("Enter Title: ");
        String title = sc.next();

        System.out.print("Enter Director: ");
        String director = sc.next();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        System.out.print("Enter Rating: ");
        double rating = sc.nextDouble();

        return new MovieNode(title, director, year, rating);
    }

    static void addFirst() {
        MovieNode newNode = createMovie();

        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    static void addLast() {
        MovieNode newNode = createMovie();

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    static void addPosition() {
        System.out.print("Enter Position: ");
        int pos = sc.nextInt();

        if (pos < 1) {
            System.out.println("Invalid Position");
            return;
        }

        if (pos == 1) {
            addFirst();
            return;
        }

        MovieNode temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Position");
            return;
        }

        if (temp == tail) {
            addLast();
            return;
        }

        MovieNode newNode = createMovie();

        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;
    }

    static void delete() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        System.out.print("Enter Title: ");
        String title = sc.next();

        MovieNode temp = head;

        while (temp != null && !temp.title.equalsIgnoreCase(title)) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Movie Not Found");
            return;
        }

        if (temp == head) {
            head = head.next;
        } else {
            temp.prev.next = temp.next;
        }

        if (temp == tail) {
            tail = tail.prev;
        } else {
            temp.next.prev = temp.prev;
        }

        temp.next = null;
        temp.prev = null;

        if (head == null) {
            tail = null;
        }

        System.out.println("Movie Deleted");
    }

    static void search() {
        System.out.println("1. Search by Director");
        System.out.println("2. Search by Rating");
        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();

        MovieNode temp = head;
        boolean found = false;

        if (ch == 1) {
            System.out.print("Enter Director: ");
            String director = sc.next();

            while (temp != null) {
                if (temp.director.equalsIgnoreCase(director)) {
                    displayMovie(temp);
                    found = true;
                }
                temp = temp.next;
            }
        } else if (ch == 2) {
            System.out.print("Enter Rating: ");
            double rating = sc.nextDouble();

            while (temp != null) {
                if (temp.rating == rating) {
                    displayMovie(temp);
                    found = true;
                }
                temp = temp.next;
            }
        } else {
            System.out.println("Invalid Choice");
            return;
        }

        if (!found) {
            System.out.println("Movie Not Found");
        }
    }

    static void displayMovie(MovieNode temp) {
        System.out.println("Title: " + temp.title);
        System.out.println("Director: " + temp.director);
        System.out.println("Year: " + temp.year);
        System.out.println("Rating: " + temp.rating);
    }

    static void displayForward() {
        MovieNode temp = head;

        if (temp == null) {
            System.out.println("List is Empty");
            return;
        }

        while (temp != null) {
            displayMovie(temp);
            temp = temp.next;
        }
    }

    static void displayReverse() {
        MovieNode temp = tail;

        if (temp == null) {
            System.out.println("List is Empty");
            return;
        }

        while (temp != null) {
            displayMovie(temp);
            temp = temp.prev;
        }
    }

    static void updateRating() {
        System.out.print("Enter Title: ");
        String title = sc.next();

        MovieNode temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                System.out.print("Enter New Rating: ");
                temp.rating = sc.nextDouble();
                System.out.println("Rating Updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Movie Not Found");
    }

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1. Add Beginning");
            System.out.println("2. Add End");
            System.out.println("3. Add Position");
            System.out.println("4. Delete Movie");
            System.out.println("5. Search Movie");
            System.out.println("6. Display Forward");
            System.out.println("7. Display Reverse");
            System.out.println("8. Update Rating");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addFirst(); break;
                case 2: addLast(); break;
                case 3: addPosition(); break;
                case 4: delete(); break;
                case 5: search(); break;
                case 6: displayForward(); break;
                case 7: displayReverse(); break;
                case 8: updateRating(); break;
                case 9: System.out.println("Exit"); break;
                default: System.out.println("Invalid Choice");
            }

        } while (choice != 9);
    }
}
