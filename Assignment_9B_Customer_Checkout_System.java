import java.util.Scanner;

class CircularQueue {
    int size = 5;
    String[] queue = new String[size];
    int front = -1;
    int rear = -1;

    void enqueue(String x) {
        if (isFull()) {
            System.out.println("Queue is full");
        } else if (isEmpty()) {
            front = (front + 1) % size;
            rear = (rear + 1) % size;
            queue[rear] = x;
        } else {
            rear = (rear + 1) % size;
            queue[rear] = x;
        }
    }

    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        } else if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    void display() {
        if (front == -1 && rear == -1) {

            System.out.println("Customer list is Empty");
        } else if (front <= rear) {
            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
        } else if (rear < front) {
            for (int i = front; i < size; i++) {
                System.out.print(queue[i] + " ");
            }
            for (int i = 0; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }
        }
        System.out.println();
    }

    boolean isFull() {
        return (rear + 1) % size == front;
    }

    boolean isEmpty() {
        return front == -1 && rear == -1;
    }
}

public class Assignment_9B_Customer_Checkout_System {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        boolean open = true;
        CircularQueue q = new CircularQueue();
        while (true) {
            System.out.println();
            System.out.println("1. Customer arrival");
            System.out.println("2. Customer checkout");
            System.out.println("3. Close Checkout Counter");
            System.out.println("4. View customer");
            System.out.println("5. Exit");
            System.out.println();
            System.out.println("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    if (open) {
                        System.out.println("Enter the name of the Customer: ");
                        q.enqueue(sc.nextLine());
                    } else {
                        System.out.println("Counter is closed!");
                    }
                    break;
                case 2:
                    q.dequeue();
                    break;
                case 3:
                    System.out.println("Closing the checkout counter");
                    open = false;
                    break;
                case 4:
                    System.out.println("Displaying the Coustomer");
                    q.display();
                    break;
                case 5:
                    System.out.println("Exiting the program...");
                    sc.close();
                    return;
                default:
                    break;
            }
        }
    }
}