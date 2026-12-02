
import java.util.Scanner;

class Node {
    String itemName;
    int itemId;
    int quantity;
    double price;
    Node next;

    Node(String name, int id, int quantity, double price) {
        this.itemName = name;
        this.itemId = id;
        this.quantity = quantity;
        this.price = price;
        this.next = null;
    }
}

class Inventory {
    Node head = null;

    // 1. Add item at beginning
    void addBeginning(String name, int id, int qty, double price) {
        Node newNode = new Node(name, id, qty, price);
        newNode.next = head;
        head = newNode;
        System.out.println("Item added successfully.");
    }

    // 2. Add item at end
    void addEnd(String name, int id, int qty, double price) {
        Node newNode = new Node(name, id, qty, price);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Item added successfully.");
    }

    // 3. Add item at specific position (1-based)
    void addPosition(String name, int id, int qty, double price, int pos) {
        if (pos < 1) {
            System.out.println("Invalid position.");
            return;
        }

        if (pos == 1) {
            addBeginning(name, id, qty, price);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid position.");
            return;
        }

        Node newNode = new Node(name, id, qty, price);
        newNode.next = temp.next;
        temp.next = newNode;

        System.out.println("Item added successfully.");
    }

    // 4. Remove item using ID
    void removeItem(int id) {
        if (head == null) {
            System.out.println("Inventory is empty.");
            return;
        }

        if (head.itemId == id) {
            head = head.next;
            System.out.println("Item removed.");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.itemId != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Item not found.");
        } else {
            temp.next = temp.next.next;
            System.out.println("Item removed.");
        }
    }

    // 5. Update quantity using ID
    void updateQuantity(int id, int qty) {
        Node temp = head;

        while (temp != null) {
            if (temp.itemId == id) {
                temp.quantity = qty;
                System.out.println("Quantity updated.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found.");
    }

    // 6. Search using ID
    void searchID(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.itemId == id) {
                System.out.println("Item Found:");
                displayItem(temp);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found.");
    }

    // 7. Search using Name
    void searchName(String name) {
        Node temp = head;

        while (temp != null) {
            if (temp.itemName.equalsIgnoreCase(name)) {
                System.out.println("Item Found:");
                displayItem(temp);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found.");
    }

    // 8. Calculate total inventory value
    void totalValue() {
        double total = 0;
        Node temp = head;

        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }

        System.out.println("Total Inventory Value = " + total);
    }

    // 9. Sort by name or price
    void sort(String type, String order) {
        for (Node i = head; i != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {

                boolean swap = false;

                if (type.equalsIgnoreCase("name")) {
                    int result = i.itemName.compareToIgnoreCase(j.itemName);

                    if (order.equalsIgnoreCase("asc") && result > 0)
                        swap = true;

                    if (order.equalsIgnoreCase("desc") && result < 0)
                        swap = true;
                }

                else if (type.equalsIgnoreCase("price")) {
                    if (order.equalsIgnoreCase("asc") && i.price > j.price)
                        swap = true;

                    if (order.equalsIgnoreCase("desc") && i.price < j.price)
                        swap = true;
                }

                if (swap) {
                    String name = i.itemName;
                    int id = i.itemId;
                    int qty = i.quantity;
                    double price = i.price;

                    i.itemName = j.itemName;
                    i.itemId = j.itemId;
                    i.quantity = j.quantity;
                    i.price = j.price;

                    j.itemName = name;
                    j.itemId = id;
                    j.quantity = qty;
                    j.price = price;
                }
            }
        }

        System.out.println("Inventory sorted successfully.");
    }

    // Display one item
    void displayItem(Node temp) {
        System.out.println("Name: " + temp.itemName);
        System.out.println("ID: " + temp.itemId);
        System.out.println("Quantity: " + temp.quantity);
        System.out.println("Price: " + temp.price);
    }

    // Display all items
    void display() {
        if (head == null) {
            System.out.println("Inventory is empty.");
            return;
        }

        Node temp = head;

        System.out.println("\n--- Inventory List ---");

        while (temp != null) {
            displayItem(temp);
            System.out.println("----------------");
            temp = temp.next;
        }
    }
}

public class InventoryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inv = new Inventory();

        while (true) {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add at Beginning");
            System.out.println("2. Add at End");
            System.out.println("3. Add at Position");
            System.out.println("4. Remove Item");
            System.out.println("5. Update Quantity");
            System.out.println("6. Search by ID");
            System.out.println("7. Search by Name");
            System.out.println("8. Total Inventory Value");
            System.out.println("9. Sort Inventory");
            System.out.println("10. Display Inventory");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                case 2:
                case 3:
                    System.out.print("Enter Item Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Item ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    if (choice == 1)
                        inv.addBeginning(name, id, qty, price);

                    else if (choice == 2)
                        inv.addEnd(name, id, qty, price);

                    else {
                        System.out.print("Enter Position: ");
                        int pos = sc.nextInt();
                        inv.addPosition(name, id, qty, price, pos);
                    }
                    break;

                case 4:
                    System.out.print("Enter Item ID: ");
                    inv.removeItem(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Item ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter New Quantity: ");
                    qty = sc.nextInt();

                    inv.updateQuantity(id, qty);
                    break;

                case 6:
                    System.out.print("Enter Item ID: ");
                    inv.searchID(sc.nextInt());
                    break;

                case 7:
                    System.out.print("Enter Item Name: ");
                    inv.searchName(sc.nextLine());
                    break;

                case 8:
                    inv.totalValue();
                    break;

                case 9:
                    System.out.print("Sort by (name/price): ");
                    String type = sc.nextLine();

                    System.out.print("Order (asc/desc): ");
                    String order = sc.nextLine();

                    inv.sort(type, order);
                    break;

                case 10:
                    inv.display();
                    break;

                case 11:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
