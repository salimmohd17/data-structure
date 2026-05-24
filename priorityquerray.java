import java.util.Scanner;
//priority queue remove higjest priority,smaller number high priority.

class priorityqueuearray1{
    int rear=-1;
    int size;
    int [] priorityqueuearray1;
    priorityqueuearray1(int size){
        this.size=size;
        priorityqueuearray1=new int[size];
    }
  void push(int value){
    if(rear == size - 1){
        System.out.println("Queue is full");
    } else {
        int i;
        for(i = rear; i >= 0; i--){
            if(value < priorityqueuearray1[i]){
                priorityqueuearray1[i+1] = priorityqueuearray1[i];
            } else {
                break;
            }
        }
        priorityqueuearray1[i+1] = value;
        rear = rear + 1;
    }
}

     void pop(){
    if(rear == -1){
        System.out.println("Queue is empty");
    }
    else{
        System.out.println(priorityqueuearray1[0] + " removed");
        for(int i = 0; i < rear; i++){
            priorityqueuearray1[i] = priorityqueuearray1[i+1];
        }
        rear = rear - 1;
    }
}

     void display(){
        if (rear==-1){
            System.out.println("empty");
        }
        else{
            for(int i=0;i<=rear;i++){
            System.out.print(priorityqueuearray1[i]+",");
            }
            System.out.println();
        }
     }
    
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter size:");
        int size = input.nextInt();

        priorityqueuearray1 s = new priorityqueuearray1(size);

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
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        input.close();
    }
}