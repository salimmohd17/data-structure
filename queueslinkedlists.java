import java.util.Scanner;

class queueslinkedlists1{
    class node{
        int data;
        node next;
        int priority;
        node(int value){
            data=value;
            next=null;
        }
        node(int value,int pr){
            data=value;
            priority=pr;
            next=null;
        }
    }
    node front=null;
    node rear=null;

    void pushlinear(int value){
        node newnode=new node(value);
        if(rear==null){
            front=rear=newnode;
            return;
        } 
        else{
            rear.next=newnode;
            rear=newnode;
        }
    }
    void linearpop(){
        if(front==null){
            System.out.println("empty queue");
        }
        else{
            front=front.next;
            if(front==null){
                rear=null;
            }
        }
    }

    void pushcircular(int value){
        node newnode=new node(value);
        if(front==null){
            front=rear=newnode;
            rear.next=front;
        }
        else{
            rear.next=newnode;
            rear=newnode;
            rear.next=front;
        }
    }
    void popcircular(){
        if(front==null){
            System.out.println("queue is empty");
            return;
        }
        if(front==rear){
            front=rear=null;
        } else{
            front=front.next;
            rear.next=front;
        }
    }
    void displaycircular(){
        if(front==null){
            System.out.println("queue empty");
            return;
        }
        node temp=front;
        do{
            System.out.println(temp.data+",");
            temp=temp.next;
        }while(temp!=front);
        System.out.println();
    }

    void pushpriority(int value,int pr){
        node newnode=new node(value,pr);
        if(front==null || pr<front.priority){
            newnode.next=front;
            front=newnode;
            return;
        }
        node temp=front;
        while(temp.next!=null && temp.next.priority<=pr){
            temp=temp.next;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }
    void poppriority(){
        if(front==null){
            System.out.println("empty queue");
            return;
        }
        System.out.println(front.data +"removed");
        front=front.next;
    }

    void displayprioritynalinear(){
        node temp=front;
        while(temp!=null){
            System.out.println(temp.data+",");
            temp=temp.next;
        }
        System.out.println("null");
        System.out.println();
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        queueslinkedlists1 q = new queueslinkedlists1();

        int choice, value, priority;

        do {
            System.out.println("\n--- QUEUE MENU ---");
            System.out.println("1. Linear Enqueue");
            System.out.println("2. Linear Dequeue");
            System.out.println("3. Circular Enqueue");
            System.out.println("4. Circular Dequeue");
            System.out.println("5. Priority Enqueue");
            System.out.println("6. Priority Dequeue");
            System.out.println("7. Display linear na priority");
            System.out.println("8. Display circular");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    q.pushlinear(value);
                    break;

                case 2:
                    q.linearpop();
                    break;

                case 3:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    q.pushcircular(value);
                    break;

                case 4:
                    q.popcircular();
                    break;

                case 5:
                    System.out.print("Enter value: ");
                    value = sc.nextInt();
                    System.out.print("Enter priority: ");
                    priority = sc.nextInt();
                    q.pushpriority(value, priority);
                    break;

                case 6:
                    q.poppriority();
                    break;

                case 7:
                    q.displayprioritynalinear();
                    break;
                case 8:
                    q.displaycircular();
                    break;
                case 9:
                    System.out.println("Exit");
                    break;
            }

        } while (choice != 9);
    }


}