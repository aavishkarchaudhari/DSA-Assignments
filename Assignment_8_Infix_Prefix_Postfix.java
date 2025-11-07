import java.util.Scanner;

class Node<T> {
    T data;
    Node<T> next;

    Node(T data) {
        this.data = data;
    }
}

class Stack<T> {
    Node<T> head = null;
    Node<T> tail = null;

    public void push(T value) {
        Node<T> temp = new Node<>(value);

        if (head == null) {
            head = tail = temp;
        } else {
            temp.next = head;
            head = temp;
        }
    }

    public T pop() {
        if (head == null) {
            return null;
        }
        T x = head.data;
        head = head.next;
        return x;
    }

    public T peek() {
        if (head == null)
            return null;
        return head.data;
    }

    public void display(Node<T> start) {
        Node<T> temp = start;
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

public class Assignment_8_Infix_Prefix_Postfix {

    public static boolean isOperator(char op) {
        return (op == '+' || op == '-' || op == '*' || op == '/' || op == '(' || op == ')');
    }

    public static int priority(char ch) {
        if (ch == '+' || ch == '-')
            return 1;
        else
            return 2;
    }

    public static String reverseAndSwap(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            if (ch == '(') {
                sb.append(')');
            } else if (ch == ')') {
                sb.append('(');
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public static String infixToPrefix(String exp) {
        return reverseAndSwap(infixToPostfix(reverseAndSwap(exp)));
    }

    public static String infixToPostfix(String exp) {
        Stack<Character> op = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                sb.append(ch);
            } else if (ch == '(') {
                op.push('(');
            } else if (ch == ')') {
                while (!op.isEmpty() && op.peek() != '(') {
                    sb.append(op.pop());
                }
                op.pop();
            } else if (isOperator(ch)) {
                while (!op.isEmpty() && op.peek() != '(' && priority(ch) <= priority(op.peek())) {
                    sb.append(op.pop());
                }
                op.push(ch);
            }
        }

        while (!op.isEmpty()) {
            sb.append(op.pop());
        }

        return sb.toString();
    }

    public static int evaluatePostfix(String exp) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char ch = exp.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(Integer.parseInt(ch + ""));
            } else {
                int op2 = st.pop();
                int op1 = st.pop();

                if (ch == '+')
                    st.push(op1 + op2);
                if (ch == '-')
                    st.push(op1 - op2);
                if (ch == '*')
                    st.push(op1 * op2);
                if (ch == '/')
                    st.push(op1 / op2);
            }
        }

        return st.pop();
    }

    public static int evaluatePrefix(String exp) {
        Stack<Integer> st = new Stack<>();

        for (int i = exp.length() - 1; i >= 0; i--) {
            char ch = exp.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(Integer.parseInt(ch + ""));
            } else {
                int op1 = st.pop();
                int op2 = st.pop();

                if (ch == '+')
                    st.push(op1 + op2);
                if (ch == '-')
                    st.push(op1 - op2);
                if (ch == '*')
                    st.push(op1 * op2);
                if (ch == '/')
                    st.push(op1 / op2);
            }
        }

        return st.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exp = "";
        int choice = -1;

        while (true) {

            System.out.println();
            System.out.println("1. Convert Infix to Postfix");
            System.out.println("2. Convert Infix to Prefix");
            System.out.println("3. Evaluate Postfix Expression");
            System.out.println("4. Evaluate Prefix Expression");
            System.out.println("5. Exit");
            System.out.println();

            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter the string: ");
                    exp = sc.nextLine();
                    System.out.println(infixToPostfix(exp));
                    break;
                case 2:
                    System.out.println("Enter the string: ");
                    exp = sc.nextLine();
                    System.out.println(infixToPrefix(exp));
                    break;

                case 3:
                    System.out.println("Enter the string: ");
                    exp = sc.nextLine();
                    System.out.println(evaluatePostfix(exp));
                    break;

                case 4:
                    System.out.println("Enter the string: ");
                    exp = sc.nextLine();
                    System.out.println(evaluatePrefix(exp));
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
