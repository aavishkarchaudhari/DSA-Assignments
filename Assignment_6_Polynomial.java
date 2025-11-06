import java.util.Scanner;

class Node {
    int coef;
    int exp;
    Node next;

    Node(int coef, int exp) {
        this.coef = coef;
        this.exp = exp;
    }
}

class Polynomial {
    Node head = null;
    Node tail = null;

    void insertTerm(int coefficient, int exponent) {
        Node term = new Node(coefficient, exponent);
        if (head == null) {
            head = tail = term;
        } else {
            tail.next = term;
            tail = tail.next;
        }
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.coef + "x^" + temp.exp);
            temp = temp.next;
            if (temp != null)
                System.out.print(" + ");
        }
        System.out.println();
    }

    Polynomial addPolynomial(Polynomial poly1, Polynomial poly2) {
        Node p1 = poly1.head;
        Node p2 = poly2.head;

        Polynomial result = new Polynomial();

        while (p1 != null && p2 != null) {
            if (p1.exp == p2.exp) {
                result.insertTerm(p1.coef + p2.coef, p1.exp);
                p1 = p1.next;
                p2 = p2.next;
            } else if (p1.exp > p2.exp) {
                result.insertTerm(p1.coef, p1.exp);
                p1 = p1.next;
            } else {
                result.insertTerm(p2.coef, p2.exp);
                p2 = p2.next;
            }
        }

        while (p1 != null) {
            result.insertTerm(p1.coef, p1.exp);
            p1 = p1.next;
        }

        while (p2 != null) {
            result.insertTerm(p2.coef, p2.exp);
            p2 = p2.next;
        }

        return result;
    }
}

public class Assignment_6_Polynomial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Polynomial p1 = new Polynomial();
        Polynomial p2 = new Polynomial();

        System.out.print("Enter number of terms in first polynomial: ");
        int n1 = sc.nextInt();

        for (int i = 0; i < n1; i++) {
            int coef = sc.nextInt();
            int exp = sc.nextInt();
            p1.insertTerm(coef, exp);
        }

        System.out.print("Enter number of terms in second polynomial: ");
        int n2 = sc.nextInt();

        for (int i = 0; i < n2; i++) {
            int coef = sc.nextInt();
            int exp = sc.nextInt();
            p2.insertTerm(coef, exp);
        }

        System.out.print("First Polynomial: ");
        p1.display();

        System.out.print("Second Polynomial: ");
        p2.display();

        Polynomial result = new Polynomial();
        result = result.addPolynomial(p1, p2);

        System.out.print("Resultant Polynomial after Addition: ");
        result.display();

        sc.close();
    }
}
