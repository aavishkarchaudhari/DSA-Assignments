import java.util.Scanner;

class Student {
    int rollno;
    String name;
    float sgpa;
}

public class Assignment_1_StudentDataBase {

    // (a) Insertion Sort by Roll Number
    public static void insertionSortByRoll(Student[] arr, int n) {
        for (int i = 1; i < n; i++) {
            Student curr = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].rollno > curr.rollno) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = curr;
        }
    }

    // (b) Shell Sort by Name (Alphabetical)
    public static void shellSortByName(Student[] arr, int n) {
        for (int gap = n / 2; gap >= 1; gap /= 2) {
            for (int j = gap; j < n; j++) {
                for (int i = j - gap; i >= 0; i -= gap) {
                    if (arr[i + gap].name.compareToIgnoreCase(arr[i].name) >= 0) {
                        break;
                    } else {
                        Student temp = arr[i + gap];
                        arr[i + gap] = arr[i];
                        arr[i] = temp;
                    }
                }
            }
        }
    }

    // (c) Radix Sort by SGPA (Descending)
    // To apply radix sort, we'll sort by integer equivalent (SGPA * 100)
    public static void radixSortBySGPA(Student[] arr, int n) {
        // Find the max SGPA (as integer)
        int max = (int) (arr[0].sgpa * 100);
        for (int i = 1; i < n; i++) {
            int sgpaInt = (int) (arr[i].sgpa * 100);
            if (sgpaInt > max)
                max = sgpaInt;
        }

        // Perform counting sort for every digit place
        for (int place = 1; max / place > 0; place *= 10)
            countingSortBySGPA(arr, n, place);

        // Reverse for descending order
        for (int i = 0; i < n / 2; i++) {
            Student temp = arr[i];
            arr[i] = arr[n - i - 1];
            arr[n - i - 1] = temp;
        }
    }

    // Counting Sort used in Radix Sort
    public static void countingSortBySGPA(Student[] arr, int n, int place) {
        Student[] output = new Student[n];
        int[] count = new int[10];

        // Step 1: Count frequencies
        for (int i = 0; i < n; i++) {
            int num = (int) (arr[i].sgpa * 100);
            int digit = (num / place) % 10;
            count[digit]++;
        }

        // Step 2: Prefix sum for stable positions
        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        // Step 3: Build output array (stable sort)
        for (int i = n - 1; i >= 0; i--) {
            int num = (int) (arr[i].sgpa * 100);
            int digit = (num / place) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Step 4: Copy back to original array
        for (int i = 0; i < n; i++)
            arr[i] = output[i];
    }

    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int value : arr) {
            if (value > max)
                max = value;
        }
        return max;
    }

    // Display all students
    static void display(Student[] arr, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("Roll No: " + arr[i].rollno + ", Name: " + arr[i].name + ", SGPA: " + arr[i].sgpa);
        }
    }

    // Display top 10 toppers
    static void displayToppers(Student[] arr, int n) {
        System.out.println("\nTop 10 Toppers:");
        int limit = Math.min(10, n);
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + arr[i].name + " (SGPA: " + arr[i].sgpa + ")");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student[] s = new Student[100]; // array of Student objects
        int choice;
        int i = 0;
        do {
            s[i] = new Student(); // dynamic memory allocation for each object
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("Roll No: ");
            s[i].rollno = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Name: ");
            s[i].name = sc.nextLine();
            System.out.print("SGPA: ");
            s[i].sgpa = sc.nextFloat();

            System.out.print("Do you want to add another student? (1 for Yes / 0 for No): ");
            choice = sc.nextInt();
        } while (++i < 100 && choice == 1);

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("1. Sort by Roll Number (Insertion Sort)");
            System.out.println("2. Sort by Name (Shell Sort)");
            System.out.println("3. Display Top 10 Toppers (Radix Sort by SGPA)");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertionSortByRoll(s, i);
                    System.out.println("\nSorted by Roll Number:");
                    display(s, i);
                    break;

                case 2:
                    shellSortByName(s, i);
                    System.out.println("\nSorted by Name (Alphabetical):");
                    display(s, i);
                    break;

                case 3:
                    radixSortBySGPA(s, i);
                    displayToppers(s, i);
                    break;

                case 4:
                    display(s, i);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
