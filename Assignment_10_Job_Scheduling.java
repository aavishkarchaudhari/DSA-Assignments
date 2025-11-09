import java.util.Scanner;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
    }
}

class Deque {
    Node front = null;
    Node rear = null;

    public void insertFront(String job) {
        Node temp = new Node(job);
        if (front == null) {
            front = rear = temp;
        } else {
            temp.next = front;
            front = temp;
        }
    }

    public void insertLast(String job) {
        Node temp = new Node(job);
        if (front == null) {
            front = rear = temp;
        } else {
            rear.next = temp;
            rear = rear.next;
        }
    }

    public void deleteFirst() {
        if (front == null) {
            System.out.println("JobList is Empty");
        } else if (front == null) {
            front = rear = null;
        } else {
            front = front.next;
        }
    }

    public void deleteLast() {
        if (front == null) {
            System.out.println("JobList is Empty");
        } else if (front == null) {
            front = rear = null;
        } else {
            Node temp = front;
            while (temp.next != rear) {
                temp = temp.next;
            }
            temp.next = null;
            rear = temp;
        }
    }

    public void display() {
        if (front == null) {
            System.out.println("JobList is Empty!");
        } else {
            Node temp = front;
            int index = 1;
            while (temp != null) {
                System.out.println(index + ". " + temp.data);
                temp = temp.next;
                index++;
            }
        }
        System.out.println();
    }

    public void searchJob(String Job) {
        if (front == null) {
            System.out.println("JobList is Empty!");
        } else {
            Node temp = front;

            while (temp != null) {
                if (temp.data.equals(Job)) {
                    System.out.println(Job + " Job is found");
                    return;
                }
                temp = temp.next;
            }
            System.out.println(Job + " Job is not found");
        }
    }
}

public class Assignment_10_Job_Scheduling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        int x = -1;
        String p = "";

        Deque d = new Deque();

        while (true) {
            System.out.println();
            System.out.println("Job scheduling system for a manufacturing plant");
            System.out.println("1. Add Job");
            System.out.println("2. Remove Job");
            System.out.println("3. Display Job");
            System.out.println("4. Search Job");
            System.out.println("5. Exit");
            System.out.println();

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.println("1. Insert the Job at first");
                    System.out.println("2. Insert the Job at last");
                    x = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the name of the Job: ");
                    p = sc.nextLine();
                    switch (x) {
                        case 1:
                            d.insertFront(p);
                            break;

                        case 2:
                            d.insertLast(p);
                            break;

                        default:
                            break;
                    }
                    break;

                case 2:
                    System.out.println("1. Remove the Job at first");
                    System.out.println("2. Remove the Job at last");
                    x = sc.nextInt();
                    switch (x) {
                        case 1:
                            d.deleteFirst();
                            ;
                            break;

                        case 2:
                            d.deleteLast();
                            ;

                        default:
                            break;
                    }
                    break;

                case 3:
                    System.out.println("Displaying the Job");
                    d.display();
                    break;

                case 4:
                    System.out.print("Enter the Job name to search: ");
                    p = sc.nextLine();
                    d.searchJob(p);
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