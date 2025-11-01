import java.util.Scanner;

public class Assignment_3_Music_Playlist {

    public static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
        }
    }

    public static class LinkedList {
        Node head = null;
        Node tail = null;
        private int size = 0;

        public void insertAtBeginning(String music) {
            Node song = new Node(music);

            if (head == null) {
                head = tail = song;
            } else {
                song.next = head;
                head = song;
            }

            size++;
        }

        public void insertAtEnd(String music) {
            Node song = new Node(music);

            if (head == null) {
                head = tail = song;
            } else {
                tail.next = song;
                tail = tail.next;
            }

            size++;
        }

        public void insertAtPosition(String music, int index) {
            Node song = new Node(music);

            if (index < 0 || index > size) {
                System.out.println("Enter the valid music number!");
                return;
            } else if (index == 0) {
                insertAtBeginning(music);
            } else if (index == size) {
                insertAtEnd(music);
            } else {
                Node temp = head;

                for (int i = 0; i < index - 1; i++) {
                    temp = temp.next;
                }

                song.next = temp.next;
                temp.next = song;

                size++;
            }
        }

        public void deleteAtBeginning() {
            if (head == null) {
                System.out.println("Playlist is empty!");
                return;
            }

            head = head.next;
            size--;
        }

        public void deleteAtEnd() {
            if (head == null) {
                System.out.println("Playlist is empty!");
            } else if (head.next == null) {
                head = tail = null;
                size--;
            } else {
                Node temp = head;

                while (temp.next.next != null) {
                    temp = temp.next;
                }
                temp.next = null;
                tail = temp;

                size--;
            }
        }

        public void deleteAtPosition(int index) {

            if (index < 0 || index >= size) {
                System.out.println("Enter the valid music number!");
                return;
            } else if (index == 0) {
                deleteAtBeginning();
            } else if (index == size - 1) {
                deleteAtEnd();
            } else {
                Node temp = head;

                for (int i = 0; i < index - 1; i++) {
                    temp = temp.next;
                }
                temp.next = temp.next.next;
                size--;
            }
        }

        public void playSpecificSong(String music) {
            Node temp = head;

            while (temp != null) {
                if (music.equals(temp.data)) {
                    System.out.println("Playing the music " + music + "...");
                    return;
                }

                temp = temp.next;
            }

            System.out.println("Music is not found!");
        }

        public void display() {
            if (head == null) {
                System.out.println("Playlist is Empty!");
            } else {
                Node temp = head;
                int index = 1;
                while (temp != null) {
                    System.out.println(index + ". " + temp.data);
                    temp = temp.next;
                    index++;
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedList ll = new LinkedList();
        int choice;

        System.out.println();
        System.out.println("1. Insert music in playlist\n" + "\t 1. Add at beginning\n" + "\t 2. Add at end\n"
                + "\t 3. Add at position\n");
        System.out.println("2. Delete music in playlist\n" + "\t 1. Delete at beginning\n" + "\t 2. Delete at end\n"
                + "\t 3. Delete at position\n");
        System.out.println("3. Play a Specific Song");
        System.out.println("4. Display Playlist");
        System.out.println("5. Exit");
        System.out.println();

        do {
            System.out.println();

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            String music = "";

            switch (choice) {
                case 1:
                    System.out.print("Enter your choice for where you want to add: ");
                    int addoption = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the music name you want to add: ");
                    music = sc.nextLine();

                    switch (addoption) {
                        case 1:
                            ll.insertAtBeginning(music);
                            break;

                        case 2:
                            ll.insertAtEnd(music);
                            break;

                        case 3:
                            System.out.println("Enter the position: ");
                            int pos = sc.nextInt();
                            ll.insertAtPosition(music, pos - 1);
                            break;

                        default:
                            break;
                    }

                    break;
                case 2:
                    System.out.print("Enter your choice for where you want to delete: ");
                    int deloption = sc.nextInt();

                    switch (deloption) {
                        case 1:
                            ll.deleteAtBeginning();
                            break;

                        case 2:
                            ll.deleteAtEnd();
                            break;

                        case 3:
                            System.out.println("Enter the position: ");
                            int pos = sc.nextInt();
                            ll.deleteAtPosition(pos - 1);
                            break;

                        default:
                            break;
                    }

                    break;
                case 3:
                    System.out.println("Playing the specific song...");
                    System.out.println("Which Music you want to play ? ");
                    music = sc.nextLine();

                    ll.playSpecificSong(music);
                    break;

                case 4:
                    System.out.println("Displaying the PlayList...");
                    ll.display();
                    break;

                case 5:
                    System.out.println("Exiting");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
                    break;

            }
        } while (choice != 5);

        sc.close();
    }
}
