import java.util.*;

public class inbuiltfunctions {

    static Stack<Integer> stack = new Stack<>();
    static PriorityQueue<Integer> pq = new PriorityQueue<>();
    static Queue<Integer> queue = new LinkedList<>();
    static ArrayDeque<Integer> circularQueue = new ArrayDeque<>();
    static LinkedList<Integer> linkedList = new LinkedList<>();

    public static Scanner input = new Scanner(System.in);
    static void stackMenu() {
        System.out.println("\nSTACK");
        System.out.println("1. Push\n2. Pull (Pop)\n3. Display");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter value: ");
                stack.push(input.nextInt());
                break;
            case 2:
                if (!stack.isEmpty())
                    System.out.println("Removed: " + stack.pop());
                else
                    System.out.println("Stack is empty");
                break;
            case 3:
                System.out.println("Stack: " + stack);
                break;
        }
    }
    static void priorityQueueMenu() {
        System.out.println("\nPRIORITY QUEUE");
        System.out.println("1. Push\n2. Pull\n3. Display");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter value: ");
                pq.add(input.nextInt());
                break;
            case 2:
                if (!pq.isEmpty())
                    System.out.println("Removed: " + pq.poll());
                else
                    System.out.println("Empty");
                break;
            case 3:
                System.out.println("Priority Queue: " + pq);
                break;
        }
    }
    static void queueMenu() {
        System.out.println("\nLINEAR QUEUE");
        System.out.println("1. Push (Enqueue)\n2. Pull (Dequeue)\n3. Display");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter value: ");
                queue.add(input.nextInt());
                break;
            case 2:
                if (!queue.isEmpty())
                    System.out.println("Removed: " + queue.poll());
                else
                    System.out.println("Empty");
                break;
            case 3:
                System.out.println("Queue: " + queue);
                break;
        }
    }
    static void circularQueueMenu() {
        System.out.println("\nCIRCULAR QUEUE");
        System.out.println("1. Push\n2. Pull\n3. Display");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter value: ");
                circularQueue.offer(input.nextInt());
                break;
            case 2:
                if (!circularQueue.isEmpty())
                    System.out.println("Removed: " + circularQueue.poll());
                else
                    System.out.println("Empty");
                break;
            case 3:
                System.out.println("Circular Queue: " + circularQueue);
                break;
        }
    }
    static void linkedListMenu() {
        System.out.println("\nLINKED LIST");
        System.out.println("1. Push\n2. Pull\n3. Display");
        int choice = input.nextInt();

        switch (choice ) {
            case 1:
                System.out.print("Enter value: ");
                linkedList.add(input.nextInt());
                break;
            case 2:
                if (!linkedList.isEmpty())
                    System.out.println("Removed: " + linkedList.removeFirst());
                else
                    System.out.println("Empty");
                break;
            case 3:
                System.out.println("Linked List: " + linkedList);
                break;
        }
    }
        public static void main(String[] args) {
            int choice;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Stack");
            System.out.println("2. Priority Queue");
            System.out.println("3. Linear Queue");
            System.out.println("4. Circular Queue");
            System.out.println("5. Linked List");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();

            switch (choice) {
                case 1: stackMenu(); break;
                case 2: priorityQueueMenu(); break;
                case 3: queueMenu(); break;
                case 4: circularQueueMenu(); break;
                case 5: linkedListMenu(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }while (choice != 6);
    }
}

