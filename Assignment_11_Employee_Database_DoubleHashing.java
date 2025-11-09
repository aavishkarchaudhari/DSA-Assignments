import java.util.Scanner;

class Employee {
    int empID;
    String empName;
    boolean isEmpty;

    Employee() {
        isEmpty = true;
    }
}

class EmployeeHashTable {
    private int sizeHashTable;
    private Employee[] table;

    public EmployeeHashTable(int size) {
        sizeHashTable = size;
        table = new Employee[sizeHashTable];
        for (int i = 0; i < sizeHashTable; i++) {
            table[i] = new Employee();
        }
    }

    private int hash1(int key) {
        return key % sizeHashTable;
    }

    private int hash2(int key) {
        return 7 - (key % 7);
    }

    public void insert(int id, String name) {
        int h1 = hash1(id);
        int h2 = hash2(id);
        int index;

        for (int i = 0; i < sizeHashTable; i++) {
            index = (h1 + i * h2) % sizeHashTable;

            if (table[index].isEmpty) {
                table[index].empID = id;
                table[index].empName = name;
                table[index].isEmpty = false;
                System.out.println("Employee inserted: " + name + " (ID: " + id + ")");
                return;
            } else if (table[index].empID == id) {
                System.out.println("Duplicate ID! Employee already exists: " + table[index].empName);
                return;
            }
        }

        System.out.println("Hash table is full! Cannot insert employee: " + name);
    }

    public void search(int id) {
        int h1 = hash1(id);
        int h2 = hash2(id);
        int index;

        for (int i = 0; i < sizeHashTable; i++) {
            index = (h1 + i * h2) % sizeHashTable;

            if (!table[index].isEmpty && table[index].empID == id) {
                System.out.println("Employee found: " + table[index].empName + " (ID: " + id + ")");
                return;
            }

            if (table[index].isEmpty)
                break;
        }

        System.out.println("Employee with ID " + id + " not found.");
    }

    public void delete(int id) {
        int h1 = hash1(id);
        int h2 = hash2(id);
        int index;

        for (int i = 0; i < sizeHashTable; i++) {
            index = (h1 + i * h2) % sizeHashTable;

            if (!table[index].isEmpty && table[index].empID == id) {
                table[index].isEmpty = true;
                table[index].empName = null;
                System.out.println("Employee deleted (ID: " + id + ")");
                return;
            }

            if (table[index].isEmpty)
                break;
        }

        System.out.println("Employee with ID " + id + " not found.");
    }

    public void display() {
        System.out.println("\nEmployee Hash Table:");
        System.out.println("--------------------------------");
        for (int i = 0; i < sizeHashTable; i++) {
            if (!table[i].isEmpty) {
                System.out.println(i + ". ID: " + table[i].empID + " | Name: " + table[i].empName);
            } else {
                System.out.println(i + ".");
            }
        }
        System.out.println("--------------------------------");
    }
}

public class Assignment_11_Employee_Database_DoubleHashing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hash table size: ");
        int size = sc.nextInt();

        EmployeeHashTable ht = new EmployeeHashTable(size);
        int choice;

        do {
            System.out.println("\n--- Employee Database ---");
            System.out.println("1. Insert Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Display Hash Table");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();
                    ht.insert(id, name);
                    break;
                case 2:
                    System.out.print("Enter Employee ID to search: ");
                    int sid = sc.nextInt();
                    ht.search(sid);
                    break;
                case 3:
                    System.out.print("Enter Employee ID to delete: ");
                    int did = sc.nextInt();
                    ht.delete(did);
                    break;
                case 4:
                    ht.display();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
