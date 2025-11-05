import java.util.Scanner;

class Node {
    String spot;
    Node next;

    Node(String spot) {
        this.spot = spot;
    }
}

class Navigation {
    Node head = null;
    private int size = 0;

    public void addRouteAtBeginning(String route) {
        Node location = new Node(route);

        if (head == null) {
            head = location;
            head.next = head;
        } else {
            Node temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            temp.next = location;
            location.next = head;
            head = location;
        }

        size++;
    }

    public void addRouteAtEnd(String route) {
        Node location = new Node(route);

        if (head == null) {
            head = location;
            head.next = head;
        } else {
            Node temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }

            temp.next = location;
            location.next = head;
        }
        size++;
    }

    public void addRouteAtPosition(String route, int index) {
        Node location = new Node(route);

        if (index < 0 || index > size) {
            System.out.println("Enter the valid route number!");
            return;
        } else if (index == 0) {
            addRouteAtBeginning(route);
        } else if (index == size) {
            addRouteAtEnd(route);
        } else {
            Node temp = head;

            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            location.next = temp.next;
            temp.next = location;
            size++;
        }
    }

    public void deleteRouteAtBeginning() {
        if (head == null) {
            System.out.println("No route to delete");
            return;
        }
        if (head.next == head) {
            head = null;
        } else {
            Node temp = head;

            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = head.next;
            head = head.next;
        }
        size--;
    }

    public void deleteRouteAtEnd() {
        if (head == null) {
            System.out.println("No route to delete");
            return;
        }
        if (head.next == head) {
            head = null;
        } else {
            Node temp = head;

            while (temp.next.next != head) {
                temp = temp.next;
            }

            temp.next = head;
        }

        size--;
    }

    public void deleteRouteAtPosition(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Enter a valid position!");
            return;
        } else if (index == 0) {
            deleteRouteAtBeginning();
        } else if (index == size - 1) {
            deleteRouteAtEnd();
        } else {
            Node temp = head;

            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            temp.next = temp.next.next;
            size--;
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("No route is available!");
            return;
        }
        Node temp = head;
        do {
            System.out.print(temp.spot + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }
}

public class Assignment_5_Navigation_System {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Navigation ng = new Navigation();
        String text = "";

        System.out.println(" Navigation System");
        System.out.println("1. Add route");
        System.out.println("\t1. Add route at beginning");
        System.out.println("\t2. Add route at end");
        System.out.println("\t3. Add route at position");
        System.out.println("2. Remove route");
        System.out.println("\t1. Delete route beginning");
        System.out.println("\t2. Delete route end");
        System.out.println("\t3. Delete route position");
        System.out.println("3. Display route");
        System.out.println("4. Exit");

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
                            ng.addRouteAtBeginning(text);
                            break;
                        case 2:
                            System.out.print("Enter text: ");
                            text = sc.nextLine();
                            ng.addRouteAtEnd(text);
                            break;
                        case 3:
                            System.out.print("Enter position: ");
                            int index = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter text: ");
                            text = sc.nextLine();
                            ng.addRouteAtPosition(text, index - 1);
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
                            ng.deleteRouteAtBeginning();
                            break;
                        case 2:
                            ng.deleteRouteAtEnd();
                            break;
                        case 3:
                            System.out.print("Enter position: ");
                            int delIndex = sc.nextInt();
                            ng.deleteRouteAtPosition(delIndex - 1);
                            break;
                        default:
                            System.out.println("Invalid delete option!");
                    }
                    break;

                case 3:
                    ng.display();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
