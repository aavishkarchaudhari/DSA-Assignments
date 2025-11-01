import java.util.Scanner;

class Employee {
    int empID;
    String name;
    float salary;
}

public class Assignment_2_EmployeeDatabase {

    // ---------- MERGE SORT BY NAME ----------
    public static void merge(Employee[] e, int st, int mid, int end) {
        int size = end - st + 1;
        Employee[] temp = new Employee[size];

        int i = st;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= end) {
            if (e[i].name.compareToIgnoreCase(e[j].name) <= 0)
                temp[k++] = e[i++];
            else
                temp[k++] = e[j++];
        }

        while (i <= mid)
            temp[k++] = e[i++];

        while (j <= end)
            temp[k++] = e[j++];

        for (int index = 0; index < size; index++)
            e[st + index] = temp[index];
    }

    public static void mergeSort(Employee[] e, int st, int end) {
        if (st < end) {
            int mid = st + (end - st) / 2;
            mergeSort(e, st, mid);
            mergeSort(e, mid + 1, end);
            merge(e, st, mid, end);
        }
    }

    // ---------- QUICK SORT BY EMPLOYEE ID ----------
    public static int partition(Employee[] e, int lb, int ub) {
        int start = lb;
        int end = ub;
        Employee pivot = e[lb];

        while (start < end) {
            while (start <= ub && e[start].empID <= pivot.empID)
                start++;
            while (end >= lb && e[end].empID > pivot.empID)
                end--;

            if (start < end) {
                Employee temp = e[start];
                e[start] = e[end];
                e[end] = temp;
            }
        }

        Employee temp = e[lb];
        e[lb] = e[end];
        e[end] = temp;

        return end;
    }

    public static void quickSort(Employee[] e, int lb, int ub) {
        if (lb < ub) {
            int loc = partition(e, lb, ub);
            quickSort(e, lb, loc - 1);
            quickSort(e, loc + 1, ub);
        }
    }

    // ---------- DISPLAY ----------
    public static void display(Employee[] e, int n) {
        System.out.println("\nEmpID\t\tName\t\tSalary");
        System.out.println("----------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.println(e[i].empID + "\t\t" + e[i].name + "\t\t" + e[i].salary);
        }
        System.out.println();
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee[] e = new Employee[100];
        int x = 0;
        int y;

        do {
            e[x] = new Employee();
            System.out.print("Enter Employee ID: ");
            e[x].empID = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Employee Name: ");
            e[x].name = sc.nextLine();
            System.out.print("Enter Employee Salary: ");
            e[x].salary = sc.nextFloat();

            x++;
            System.out.print("Do you want to add another record? (1 for Yes / 0 for No): ");
            y = sc.nextInt();
        } while (y == 1);

        int choice;
        do {
            System.out.println("\n1. Display Employee Records");
            System.out.println("2. Quick Sort by EmpID");
            System.out.println("3. Merge Sort by Name");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    display(e, x);
                    break;
                case 2:
                    System.out.println("\nQuick Sort by Employee ID:");
                    quickSort(e, 0, x - 1);
                    display(e, x);
                    break;
                case 3:
                    System.out.println("\nMerge Sort by Employee Name:");
                    mergeSort(e, 0, x - 1);
                    display(e, x);
                    break;
                case 4:
                    System.out.println("Exiting Program.");
                    break;
                default:
                    System.out.println("Invalid Choice! Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
