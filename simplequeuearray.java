import java.util.Scanner;

class simplequeue1 {
    int front = -1;
    int rear = -1;
    int size;
    int[] simplequeue1;

    simplequeue1(int size) {
        this.size = size;
        simplequeue1 = new int[size];
    }

    void push(int value) {
        if (rear == size - 1) {
            System.out.println("The queue is full.");
        } else {
            if (front == -1) {
                front = 0;
            }
            rear++;
            simplequeue1[rear] = value;
        }
    }

    void pop() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Removed: " + simplequeue1[front]);
            front++;
        }
    }

    void display() {
        if (front == -1 || front > rear) {
            System.out.println("Queue is empty");
        } else {
            for (int i = front; i <= rear; i++) {
                System.out.print(simplequeue1[i]+",");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter size:");
        int size = input.nextInt();

        simplequeue1 s = new simplequeue1(size);

        int choice;
        do {
            System.out.println("Choose operations:");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("4. Exit");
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
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);

        input.close();
    }
}