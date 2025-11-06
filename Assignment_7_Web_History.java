import java.util.Scanner;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
    }
}

class Stack {
    Node head = null;
    Node tail = null;

    public void push(String website) {
        Node temp = new Node(website);

        if (head == null) {
            head = tail = temp;
        } else {
            temp.next = head;
            head = temp;
        }
    }

    public String pop() {
        if (head == null) {
            return null;
        }
        String x = head.data;
        head = head.next;
        return x;
    }

    public String peek() {
        if (head == null)
            return null;
        return head.data;
    }

    public void display(Node start) {
        Node temp = start;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public boolean isEmpty() {
        return head == null;
    }
}

public class Assignment_7_Web_History {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack st = new Stack();

        while (true) {
            System.out.println("\n--- Browser History Menu ---");
            System.out.println("1. Add visited page");
            System.out.println("2. Navigate back");
            System.out.println("3. View current page");
            System.out.println("4. Check if history is empty");
            System.out.println("5. Display browsing history");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter website URL: ");
                    String website = sc.nextLine();
                    st.push(website);
                    System.out.println(website + " added to history.");
                    break;

                case 2:
                    if (st.isEmpty()) {
                        System.out.println("History is empty! Cannot go back.");
                    } else {
                        String removed = st.pop();
                        System.out.println("Went back from: " + removed);
                    }
                    break;

                case 3:
                    if (st.isEmpty()) {
                        System.out.println("No current page, history is empty.");
                    } else {
                        System.out.println("Current page: " + st.peek());
                    }
                    break;

                case 4:
                    if (st.isEmpty()) {
                        System.out.println("History is empty.");
                    } else {
                        System.out.println("History is NOT empty.");
                    }
                    break;

                case 5:
                    System.out.println();
                    if (st.isEmpty()) {
                        System.out.println("History is empty.");
                    } else {
                        System.out.println("Browsing history: ");
                        st.display(st.head);
                        System.out.println();
                    }
                    break;

                case 6:
                    System.out.println("Exiting browser history system.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }
}
