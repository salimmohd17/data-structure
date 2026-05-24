import java.util.Scanner;

public class stackarray {
    int top = -1;
    int max;
    int[] stackarray;

    stackarray(int size) {
        max = size;
        stackarray = new int[max];
    }

    void push(int value) {
        if (top == max - 1) {
            System.out.println("Stack overflow");
        } else {
            stackarray[++top] = value;
            System.out.println(value + " pushed");
        }
    }

    void pop() {
        if (top == -1) {
            System.out.println("Stack underflow");
        } else {
            System.out.println("Value " + stackarray[top] + " removed");
            top--;
        }
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
        } else {
            for (int i = 0; i <= top; i++) {
                System.out.print(stackarray[i]+",");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter maximum size:");
        int size = input.nextInt();
        stackarray s = new stackarray(size);

        int choice;
        do {
            System.out.println("Choose operations:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter a value to add:");
                    int value = input.nextInt();
                    s.push(value);
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    s.display();
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        } while (choice >= 1 && choice <= 3);

        input.close();
    }
}