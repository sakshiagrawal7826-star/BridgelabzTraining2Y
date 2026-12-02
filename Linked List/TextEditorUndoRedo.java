
class Node {
    String text;
    Node prev;
    Node next;

    Node(String text) {
        this.text = text;
        this.prev = null;
        this.next = null;
    }
}

public class TextEditorUndoRedo {

    Node head = null;
    Node tail = null;
    Node current = null;

    int size = 0;
    final int LIMIT = 10;

    // 1. Add new text state
    void addState(String text) {

        Node newNode = new Node(text);

        if (head == null) {
            head = tail = current = newNode;
        } else {

            // Remove redo history
            current.next = null;
            tail = current;

            newNode.prev = current;
            current.next = newNode;

            current = newNode;
            tail = newNode;
        }

        size++;

        // Limit history to 10 states
        if (size > LIMIT) {
            head = head.next;
            head.prev = null;
            size--;
        }

        System.out.println("New state added: " + text);
    }

    // 2. Undo operation
    void undo() {

        if (current == null || current.prev == null) {
            System.out.println("Nothing to undo.");
            return;
        }

        current = current.prev;

        System.out.println("Undo successful.");
    }

    // 3. Redo operation
    void redo() {

        if (current == null || current.next == null) {
            System.out.println("Nothing to redo.");
            return;
        }

        current = current.next;

        System.out.println("Redo successful.");
    }

    // 4. Display current text
    void display() {

        if (current == null) {
            System.out.println("Text is empty.");
            return;
        }

        System.out.println("Current Text: " + current.text);
    }

    // Display complete history
    void displayHistory() {

        Node temp = head;

        System.out.println("\n--- Text History ---");

        while (temp != null) {

            if (temp == current) {
                System.out.println(temp.text + " <-- Current");
            } else {
                System.out.println(temp.text);
            }

            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        TextEditorUndoRedo editor =
            new TextEditorUndoRedo();

        // Adding text states
        editor.addState("Hello");
        editor.addState("Hello World");
        editor.addState("Hello World Java");
        editor.addState("Hello World Java Programming");

        // Display current text
        editor.display();

        // Undo operation
        System.out.println("\n--- Undo ---");
        editor.undo();
        editor.display();

        // Redo operation
        System.out.println("\n--- Redo ---");
        editor.redo();
        editor.display();

        // Display complete history
        editor.displayHistory();

        // Add new state after undo
        System.out.println("\n--- New State After Undo ---");
        editor.undo();
        editor.addState("Hello Java");

        editor.display();
        editor.displayHistory();
    }
}
