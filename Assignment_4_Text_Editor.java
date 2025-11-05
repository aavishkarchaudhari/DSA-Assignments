import java.util.Scanner;

class Node {
    char ch;
    Node prev;
    Node next;

    Node(char ch) {
        this.ch = ch;
    }
}

class TextEditor {
    Node head = null;
    Node tail = null;
    private int size = 0;

    public void insertAtBeginning(String text) {
        for (int i = text.length() - 1; i >= 0; i--) {
            Node temp = new Node(text.charAt(i));
            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head.prev = temp;
                head = temp;
            }
            size++;
        }
    }

    public void insertAtEnd(String text) {
        for (int i = 0; i < text.length(); i++) {
            Node temp = new Node(text.charAt(i));
            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
            size++;
        }
    }

    public void insertAtPosition(String text, int index) {
        if (index < 0 || index > size) {
            System.out.println("Enter a valid position!");
            return;
        }

        if (index == 0) {
            insertAtBeginning(text);
            return;
        } else if (index == size) {
            insertAtEnd(text);
            return;
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        for (int i = 0; i < text.length(); i++) {
            Node newNode = new Node(text.charAt(i));
            Node prevNode = current.prev;

            prevNode.next = newNode;
            newNode.prev = prevNode;

            newNode.next = current;
            current.prev = newNode;

            current = newNode;
            size++;
        }
    }

    public void deleteAtBeginning() {
        if (head == null) {
            System.out.println("No text to delete");
            return;
        }
        head = head.next;
        if (head != null)
            head.prev = null;
        else
            tail = null;
        size--;
    }

    public void deleteAtEnd() {
        if (tail == null) {
            System.out.println("No text to delete");
            return;
        }
        tail = tail.prev;
        if (tail != null)
            tail.next = null;
        else
            head = null;
        size--;
    }

    public void deleteAtPosition(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Enter a valid position!");
            return;
        }
        if (index == 0) {
            deleteAtBeginning();
            return;
        }
        if (index == size - 1) {
            deleteAtEnd();
            return;
        }

        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;
    }

    public void display() {
        if (head == null) {
            System.out.println("Text buffer is empty!");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.ch);
            temp = temp.next;
        }
        System.out.println();
    }

    public void search(String text) {
        if (head == null) {
            System.out.println("Text buffer is empty!");
            return;
        }

        StringBuilder sb = new StringBuilder();
        Node temp = head;
        while (temp != null) {
            sb.append(temp.ch);
            temp = temp.next;
        }

        String buffer = sb.toString();
        int idx = buffer.indexOf(text);

        if (idx != -1)
            System.out.println("Found " + text + " at " + (idx + 1));
        else
            System.out.println(text + " not found");
    }

    public void printReverse() {
        if (tail == null) {
            System.out.println("Text buffer is empty!");
            return;
        }

        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.ch);
            temp = temp.prev;
        }
        System.out.println();
    }
}

public class Assignment_4_Text_Editor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TextEditor editor = new TextEditor();
        String text = "";

        System.out.println(" Text Editor ");
        System.out.println("1. Insert text");
        System.out.println("\t1. Insert at beginning");
        System.out.println("\t2. Insert at end");
        System.out.println("\t3. Insert at position");
        System.out.println("2. Delete text");
        System.out.println("\t1. Delete at beginning");
        System.out.println("\t2. Delete at end");
        System.out.println("\t3. Delete at position");
        System.out.println("3. Display text");
        System.out.println("4. Search text");
        System.out.println("5. Print reverse");
        System.out.println("6. Exit");

        while (true) {
            System.out.println();
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Choose insert option: ");
                    int posInsert = sc.nextInt();
                    sc.nextLine();
                    switch (posInsert) {
                        case 1:
                            System.out.print("Enter text: ");
                            text = sc.nextLine();
                            editor.insertAtBeginning(text);
                            break;
                        case 2:
                            System.out.print("Enter text: ");
                            text = sc.nextLine();
                            editor.insertAtEnd(text);
                            break;
                        case 3:
                            System.out.print("Enter position (character index): ");
                            int index = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter text: ");
                            text = sc.nextLine();
                            editor.insertAtPosition(text, index - 1);
                            break;
                        default:
                            System.out.println("Invalid insert option!");
                    }
                    break;

                case 2:
                    System.out.println("Choose delete option: ");
                    int posDelete = sc.nextInt();
                    switch (posDelete) {
                        case 1:
                            editor.deleteAtBeginning();
                            break;
                        case 2:
                            editor.deleteAtEnd();
                            break;
                        case 3:
                            System.out.print("Enter position (character index): ");
                            int delIndex = sc.nextInt();
                            editor.deleteAtPosition(delIndex - 1);
                            break;
                        default:
                            System.out.println("Invalid delete option!");
                    }
                    break;

                case 3:
                    editor.display();
                    break;

                case 4:
                    System.out.print("Enter text to search: ");
                    sc.nextLine();
                    editor.search(sc.nextLine());
                    break;

                case 5:
                    System.out.println("Printing text in reverse:");
                    editor.printReverse();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
