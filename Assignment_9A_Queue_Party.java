import java.util.Scanner;

class Node {
    String party;
    Node next;

    Node(String party) {
        this.party = party;
    }
}

class Queue {
    Node front = null;
    Node rear = null;

    void enqueue(String name) {
        Node guest = new Node(name);

        if (isEmpty()) {
            front = rear = guest;
        } else {
            rear.next = guest;
            rear = rear.next;
        }
    }

    void dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
        } else {
            if (front == rear)
                rear = null;
            System.out.println(front.party + " is seated in the party");
            front = front.next;
        }
    }

    void display() {
        Node temp = front;

        while (temp != null) {
            System.out.println(temp.party + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    boolean isEmpty() {
        return front == null && rear == null;
    }
}

public class Assignment_9A_Queue_Party {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        String p = "";

        Queue q = new Queue();

        while (true) {
            System.out.println();
            System.out.println("1. Add Party to Waitlist");
            System.out.println("2. Seat Party");
            System.out.println("3. Display Waitlist");
            System.out.println("4. Exit");
            System.out.println();

            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter the name of the party: ");
                    p = sc.nextLine();
                    q.enqueue(p);
                    break;

                case 2:
                    q.dequeue();
                    break;

                case 3:
                    System.out.println("Displaying the Waitlist");
                    q.display();
                    break;

                case 4:
                    System.out.println("Exiting the program...");
                    sc.close();
                    return;

                default:
                    break;
            }
        }
    }
}
