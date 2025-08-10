import java.util.Scanner;

class Stack {
    private int top;
    private int maxSize;
    private int[] stack;

    // Constructor
    Stack(int size) {
        maxSize = size;
        stack = new int[maxSize];
        top = -1;
    }

    // PUSH operation
    void push(int value) {
        if (top == maxSize - 1) {
            System.out.println("Stack Overflow! Cannot push " + value);
        } else {
            stack[++top] = value;
            System.out.println(value + " pushed to stack.");
        }
    }

    // POP operation
    int pop() {
        if (top == -1) {
            System.out.println("Stack Underflow! No element to pop.");
            return -1;
        } else {
            return stack[top--];
        }
    }

    // DISPLAY operation
    void display() {
        if (top == -1) {
            System.out.println("Stack is empty.");
        } else {
            System.out.print("Stack elements: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }
}

public class StackOperations {  // ✅ Renamed this class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack stack = new Stack(5); // Stack of size 5
        int choice;

        do {
            displayMenu();  // Call function to display menu
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            processChoice(stack, choice, sc); // Call function to process choice

        } while (choice != 4);

        System.out.println("Exiting program...");
        sc.close();
    }

    // Function to display menu
    public static void displayMenu() {
        System.out.println("\n===== STACK MENU =====");
        System.out.println("1. Push");
        System.out.println("2. Pop");
        System.out.println("3. Display");
        System.out.println("4. Exit");
    }

    // Function to process user choice
    public static void processChoice(Stack stack, int choice, Scanner sc) {
        switch (choice) {
            case 1:
                System.out.print("Enter value to push: ");
                int value = sc.nextInt();
                stack.push(value);
                break;
            case 2:
                int poppedValue = stack.pop();
                if (poppedValue != -1) {
                    System.out.println("Popped element: " + poppedValue);
                }
                break;
            case 3:
                stack.display();
                break;
            case 4:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice! Please enter a number between 1 and 4.");
        }
    }
}
